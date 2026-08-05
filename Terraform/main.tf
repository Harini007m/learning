provider "aws" {
  region = "ap-south-1"
}

resource "aws_instance" "my_ec2" {
  ami           = var.instance_ami
  instance_type = var.instance_type

  tags = {
    Name = "Terraform-EC2"
  }
}

resource "aws_s3_bucket" "terraform_bucket" {
  bucket = "harinim-terraform-bucket-2026" 

  tags = {
    Name = "Terraform-S3-Bucket"
  }
}
