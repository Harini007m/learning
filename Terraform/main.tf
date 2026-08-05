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

resource "aws_ebs_volume" "my_ebs" {
  availability_zone = var.ebs_zone
  size              = var.ebs_size
  type              = "gp3"

  tags = {
    Name = "Terraform-EBS"
  }
}
