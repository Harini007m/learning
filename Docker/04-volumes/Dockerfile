FROM python:3.12-slim

WORKDIR /app

RUN mkdir /data

# RUN mkdir -p /data && chmod 777 /data

COPY app.py .

CMD ["python", "app.py"]