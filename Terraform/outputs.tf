output "instance_id" {
  description = "The ID of the EC2 instance"
  value       = aws_instance.my_ec2.id
}

output "instance_public_ip" {
  description = "The public IP address assigned to the EC2 instance"
  value       = aws_instance.my_ec2.public_ip
}

output "instance_private_ip" {
  description = "The private IP address assigned to the EC2 instance"
  value       = aws_instance.my_ec2.private_ip
}

output "instance_arn" {
  description = "The ARN of the EC2 instance"
  value       = aws_instance.my_ec2.arn
}


output "ebs_volume_id" {
  description = "The unique ID of your virtual hard drive"
  value       = aws_ebs_volume.my_ebs.id
}

output "ebs_volume_arn" {
  description = "The ARN tracking string for this storage"
  value       = aws_ebs_volume.my_ebs.arn
}