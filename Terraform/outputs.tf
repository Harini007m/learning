output "dev_bucket_arn" {
  value       = module.dev_bucket.bucket_arn
  description = "The ARN of the dev bucket from the module"
}
