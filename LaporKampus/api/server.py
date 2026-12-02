"""Small local API for the LaporKampus Android emulator demo."""

from http.server import BaseHTTPRequestHandler, HTTPServer
import json
from pathlib import Path
from threading import Lock
from urllib.parse import urlparse


DATA_FILE = Path(__file__).with_name("db.json")
DATA_LOCK = Lock()


def read_data():
    with DATA_FILE.open("r", encoding="utf-8") as file:
        return json.load(file)


def write_data(data):
    with DATA_FILE.open("w", encoding="utf-8") as file:
        json.dump(data, file, ensure_ascii=False, indent=2)
        file.write("\n")


class ApiHandler(BaseHTTPRequestHandler):
    def send_json(self, status, payload):
        body = json.dumps(payload, ensure_ascii=False).encode("utf-8")
        self.send_response(status)
        self.send_header("Content-Type", "application/json; charset=utf-8")
        self.send_header("Content-Length", str(len(body)))
        self.send_header("Access-Control-Allow-Origin", "*")
        self.send_header("Access-Control-Allow-Headers", "Content-Type")
        self.send_header("Access-Control-Allow-Methods", "GET, POST, OPTIONS")
        self.end_headers()
        self.wfile.write(body)

    def do_OPTIONS(self):
        self.send_json(204, {})

    def do_GET(self):
        path = urlparse(self.path).path.rstrip("/")
        with DATA_LOCK:
            data = read_data()
        if path == "/laporan":
            self.send_json(200, data.get("laporan", []))
            return
        if path.startswith("/laporan/"):
            try:
                report_id = int(path.rsplit("/", 1)[1])
            except ValueError:
                self.send_json(400, {"error": "ID laporan tidak valid"})
                return
            report = next(
                (item for item in data.get("laporan", []) if item["id"] == report_id),
                None,
            )
            if report is None:
                self.send_json(404, {"error": "Laporan tidak ditemukan"})
            else:
                self.send_json(200, report)
            return
        self.send_json(404, {"error": "Endpoint tidak ditemukan"})

    def do_POST(self):
        path = urlparse(self.path).path.rstrip("/")
        if path != "/laporan":
            self.send_json(404, {"error": "Endpoint tidak ditemukan"})
            return
        try:
            length = int(self.headers.get("Content-Length", "0"))
            payload = json.loads(self.rfile.read(length))
            judul = str(payload.get("judul", "")).strip()
            lokasi = str(payload.get("lokasi", "")).strip()
            if not judul or not lokasi:
                self.send_json(400, {"error": "Judul dan lokasi wajib diisi"})
                return
        except (ValueError, json.JSONDecodeError):
            self.send_json(400, {"error": "Body JSON tidak valid"})
            return

        with DATA_LOCK:
            data = read_data()
            reports = data.setdefault("laporan", [])
            report = {
                "id": max((item["id"] for item in reports), default=0) + 1,
                "judul": judul,
                "lokasi": lokasi,
                "status": "Baru",
                "petugas": None,
                "catatan": None,
            }
            reports.append(report)
            write_data(data)
        self.send_json(201, report)


if __name__ == "__main__":
    server = HTTPServer(("127.0.0.1", 3000), ApiHandler)
    print("LaporKampus API aktif di http://127.0.0.1:3000", flush=True)
    server.serve_forever()
