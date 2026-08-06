variable "aws_region" {
  type        = string
  description = "The AWS region to deploy resources into"
  default     = "ap-south-1"
}

variable "availability_zone" {
  type        = string
  description = "The specific AZ for the subnet, EC2, and EBS volume"
  default     = "ap-south-1a"
}

variable "vpc_cidr" {
  type        = string
  description = "The IP address range for the VPC"
  default     = "10.0.0.0/16"
}

variable "subnet_cidr" {
  type        = string
  description = "The IP address range for the public subnet"
  default     = "10.0.1.0/24"
}

variable "instance_ami" {
  type        = string
  description = "The AMI ID to use for the EC2 instance"
  default     = "ami-035827357e3c7e810"
}

variable "instance_type" {
  type        = string
  description = "The size/type of the EC2 instance"
  default     = "t3.micro"
}

variable "ebs_size" {
  type        = number
  description = "The size of the EBS volume in GiB"
  default     = 20
}
