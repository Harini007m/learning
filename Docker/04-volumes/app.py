import datetime

with open("/data/log.txt", "a") as file:
    file.write(f"Container started at {datetime.datetime.now()}\n")

print("Log written successfully!")