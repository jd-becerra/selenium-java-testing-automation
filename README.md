# Heroes Web UI Automation Project

## Project Overview

This project is a UI test automation exercise built using **Java** and **Selenium WebDriver**, targeting the **EPAM Heroes web application**.

The goal of the project is to practice and demonstrate:
- WebDriver API usage
- Page Object design
- Locator strategies
- Explicit and implicit waits

---

## System Under Test

**Application:** EPAM Heroes  
**Type:** Web application  
**Browser:** Google Chrome (other browsers can be used if WebDriver is changed in the tests) 

The Heroes application allows users to:
- Give badges to other EPAM members
- View badges received or given
- Like badges from profile sections

Almost every element in the application is rendered inside a **Shadow DOM**, which is handled explicitly in this project.

---

## Project Structure

The project is organized following the **Page Object / Component Object pattern**.

### Pages
- `AbstractPage`  
  Base class providing common behavior such as navigation, waits, and page loading logic.
- `HomePage`  
  Represents the Heroes home page.
- `ProfilePage`  
  Represents the user profile page and provides navigation to profile sections.

### Components
- `GiveBadgeSection`  
  Encapsulates the Give Badge form and its interactions.
- `ProfileBadgesSection`  
  Encapsulates badge listing and like functionality.
- `ProfileHistorySection`  
  Encapsulates badge history filters and history cards.

### Utilities
- `ShadowDOMUtils`  
  Utility class for interacting with elements inside Shadow DOM using FluentWait.

---

## Automated Test Scenarios

### 1. Profile History Filters Validation

**Objective:**  
Verify that history filter buttons work correctly.

**Flow:**
1. Open My Profile page.
2. Navigate to the History section.
3. For filters All, Received, and Given:
   - Click the filter button.
   - Verify the section updates accordingly.
   - For All and Received, verify that badge history is not empty.

---

### 2. Give a Badge to a Member

**Objective:**  
Validate the badge-giving flow from the home page.

**Flow:**
1. Open the Heroes home page.
2. Open the Give Badge section.
3. Select the first available badge.
4. Enter a member name.
5. Enter a comment.
6. Submit the badge.

---

### 3. Like a Badge from Profile

**Objective:**  
Validate badge liking functionality from the profile.

**Flow:**
1. Open My Profile page.
2. Navigate to the Badges section.
3. Verify available badges are displayed.
4. Select a badge.
5. Click the first available like button.
6. Verify the like button and counter update.
7. Optionally unlike the badge to restore initial state.