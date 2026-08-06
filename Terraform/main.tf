terraform {
  required_providers {
    aws = {
      source  = "hashicorp/aws"
      version = "~> 6.0"  
    }
  }
}


provider "aws" {
  region = "us-east-1"
}

# Call the local module for the Dev bucket
module "dev_bucket" {
  source      = "./modules/s3_bucket"
  bucket_name = "my-unique-dev-app-bucket-2026"
  environment = "dev"
}

# Reuse the same module for the Prod bucket
module "prod_bucket" {
  source      = "./modules/s3_bucket"
  bucket_name = "my-unique-prod-app-bucket-2026"
  environment = "prod"
}
