variable "instance_ami" {
  type        = string
  default     = "ami-035827357e3c7e810"
}


variable "instance_type" {
  type        = string
  default     = "t3.micro"
}

variable "ebs_zone" {
  type        = string
  description = "The specific AWS data center zone to place the storage"
  default     = "ap-south-1a"
}

variable "ebs_size" {
  type        = number
  description = "The size of the hard drive in GB"
  default     = 10
}