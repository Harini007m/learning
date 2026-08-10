from flask import Flask
import os

app = Flask(__name__)

DATA_FILE = "/data/message.txt"


@app.route("/")
def home():
    if os.path.exists(DATA_FILE):
        with open(DATA_FILE, "r") as file:
            message = file.read()
    else:
        message = "No message stored yet."

    return f"""
    <h1>Docker Volumes Demo</h1>
    <p>{message}</p>
    """


@app.route("/write")
def write_data():
    os.makedirs("/data", exist_ok=True)

    with open(DATA_FILE, "w") as file:
        file.write("This data is stored inside a Docker volume!")

    return "Data written successfully!"


if __name__ == "__main__":
    app.run(host="0.0.0.0", port=5000)
