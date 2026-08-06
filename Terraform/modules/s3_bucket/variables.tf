variable "bucket_name" {
  type        = string
  description = "The globally unique name for the S3 bucket"
}

variable "environment" {
  type        = string
  default     = "dev"
  description = "The environment deployment tag (e.g., dev, prod)"
}
