output "vpc_id" {
  description = "The unique ID of the newly created VPC"
  value       = aws_vpc.my_vpc.id
}

output "subnet_id" {
  description = "The unique ID of the public subnet"
  value       = aws_subnet.my_subnet.id
}

output "instance_id" {
  description = "The unique ID of the EC2 instance"
  value       = aws_instance.my_ec2.id
}

output "instance_public_ip" {
  description = "The public IP address assigned to the EC2 instance"
  value       = aws_instance.my_ec2.public_ip
}

output "ebs_volume_id" {
  description = "The unique ID of your virtual hard drive"
  value       = aws_ebs_volume.my_ebs.id
}
