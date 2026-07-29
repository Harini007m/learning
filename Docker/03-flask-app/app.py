from flask import Flask

app = Flask(__name__)

@app.route("/")
def home():
    return """
    <h1>🐳 Welcome to Docker!</h1>
    <h2>This Flask app is running inside a Docker container.</h2>
    <p>Congratulations! 🎉</p>
    """

@app.route("/about")
def about():
    return {
        "Application": "Docker Learning",
        "Framework": "Flask",
        "Status": "Running Successfully"
    }

if __name__ == "__main__":
    app.run(host="0.0.0.0", port=5000)