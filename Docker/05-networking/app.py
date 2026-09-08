from flask import Flask

app = Flask(__name__)


@app.route("/")
def home():
    return "Hello from the Flask container!"


@app.route("/api")
def api():
    return {
        "message": "Container networking is working!",
        "service": "flask-api"
    }


if __name__ == "__main__":
    app.run(host="0.0.0.0", port=5000)