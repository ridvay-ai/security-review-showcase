# Ridvay Security Review Showcase

Welcome to the **Ridvay Security Review Showcase** repository. This project is designed to demonstrate the capabilities of the Ridvay Security Action in identifying and reporting security vulnerabilities directly within your GitHub Pull Requests.

## How It Works

Ridvay Security Review is an automated security analysis tool that integrates with your CI/CD pipeline (via GitHub Actions). It scans your code for common security vulnerabilities, hardcoded secrets, and unsafe coding patterns across multiple languages.

### Key Features
- **Multi-language Support**: Scans Java, C#, Rust, TypeScript, and more.
- **PR Integration**: Comments directly on the lines of code where vulnerabilities are found.
- **Severity Levels**: Categorizes findings (Critical, High, Medium, Low) to help you prioritize fixes.
- **Actionable Feedback**: Provides clear explanations and suggested fixes for each finding.

## Seeing It In Action

To see the tool in action:

1.  **Navigate to the [Pull Requests](https://github.com/ridvay-ai/security-review-showcase/pulls) tab.**
2.  Look for PRs labeled with "Security Analysis" or "Vulnerability Demo".
3.  In the PR "Files changed" view, you will see automated comments from the Ridvay Security bot highlighting potential security issues.

## Project Structure

This repository contains basic, empty project structures for various languages to serve as a baseline for security testing:

- `/java`: A basic Maven-structured Java project.
- `/csharp`: A simple .NET 8 console application.
- `/rust`: A basic Cargo-managed Rust project.
- `/typescript`: A standard TypeScript project using npm.

## Usage

You can use this repo as a template to test the Ridvay Security Action on your own code. Simply fork this repository and enable the GitHub Action in your settings.

---
*Built with ❤️ by Ridvay.*
