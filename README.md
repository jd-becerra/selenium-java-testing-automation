# Google Cloud Pricing Calculator Automation

## Overview
This project provides a **Selenium + TestNG automation framework** for testing Google Cloud's Pricing Calculator and disposable email functionality. It supports automated generation of compute engine estimates, sharing via temporary email, and verification of the estimate consistency.

The framework is modular, with clearly defined **page objects**, **models**, **utils**, **drivers**, and **data providers** for scalable tests automation.

---

## Features
- Navigate Google Cloud and interact with the Pricing Calculator
- Fill Compute Engine configurations dynamically via data providers
- Generate pricing estimates and verify calculated costs
- Share estimates via disposable email services
- Validate email inbox accessibility and received emails
- Utilities for browser tab management, clipboard, logging, and screenshots
- Multi-browser support (Chrome, Firefox, Edge) via WebDriverManager

---

## Configure environment properties

- Config files are located in src/main/resources/config/
- Default environment is dev, can be changed via system property -Denv=<environment>

# Utilities

## BrowserUtil
- Manage browser tabs and windows

## ClipboardUtil
- Read from the system clipboard
- Clear the system clipboard

## DriverManager / DriverFactory
- Centralized WebDriver lifecycle and configuration management

## Log
- Log info, debug, and error messages using **Log4j2**

## ScreenshotUtil
- Capture screenshots for:
- Test failures
- Verification and reporting

---

# Data Models

## ComputeEngine
- Represents a compute engine configuration

## Email
- Represents an email entity with:
- Recipient
- Subject
- Body

---

# Page Objects

## GoogleCloudHomePage
- Main landing page
- Performs search actions

## SearchResultsPage
- Handles navigation through search results

## PricingCalculatorPage
- Accesses:
- Pricing calculator forms
- Promotional banners

## ComputeEngineForm
- Handles filling out the compute engine configuration form

## Email Pages
- **EmailHomePage**
- **EmailGeneratorPage**
- **EmailInboxPage**

Responsibilities:
- Disposable email generation
- Inbox access and interaction

---

# Test Strategy

- **Framework**: TestNG

## Test Groups
- `smoke`
- `regression`

## Data-Driven Testing
- Uses `ComputeEngineDataProvider`
- Supplies multiple compute engine configurations

## Test Suites

### tests.PricingCalculatorTest
- Verifies accessibility of the pricing calculator

### tests.EmailTest
- Verifies:
- Disposable email generation
- Inbox accessibility

### tests.GenerateEstimateAndShareTest
- End-to-end flow:
1. Generate a pricing estimate
2. Share the estimate via email
3. Verify price consistency between UI and email