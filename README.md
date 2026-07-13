# 🤖 Messaging Gateway Bot Setup Guide

This guide walks you through creating your official bot accounts and acquiring the necessary authentication tokens for both **Telegram** and **Viber**. These tokens must be added to your backend application configuration.

---

## 📁 1. Telegram Bot Setup

Telegram bots are created and managed through a primary system bot called the **BotFather**.

### Step-by-Step Instructions
1. Open your Telegram application and search for the verified account: `@BotFather`
2. Press **Start** or send the command `/newbot`.
3. **Choose a display name**: Enter a friendly name for your bot (e.g., `BotName Auth`).
4. **Choose a unique username**: Enter a username that must end strictly in `bot` (e.g., `bot_name_auth_bot`).
5. **Copy the API Token**: Once created, BotFather will instantly output a unique HTTP API token.
    * *Example format:* `8602542070:AAFhDhTt0Twb66AJefkUXmOhxGbRtcC5UK8`

### Important Configuration
To ensure deep-linking variables function seamlessly within your Vite UI application:
* Send the command `/setprivacy` to `@BotFather`.
* Select your newly created bot username.
* Change the privacy setting to **Disabled**. This allows your webhook to catch incoming deep-link commands text parameters accurately.

---

## 📁 2. Viber Commercial Bot Setup

Viber requires you to create a **Viber Admin Panel Account** to launch a commercial public account bot.

### Step-by-Step Instructions
1. Navigate to the official developer panel: **[partners.viber.com](https://partners.viber.com/)**
2. Log in using the mobile phone number tied to your primary active Viber mobile application account.
3. Once authenticated, click on **Create Bot Account** on the left-hand sidebar navigation.
4. **Complete the Bot Registration Form**:
    * **Account Image**: Upload a high-resolution square logo avatar.
    * **Account Name**: The public-facing name (e.g., `AhaungZay`).
    * **Uri**: A unique web alias identifier for your bot link stream.
    * **Category & Subcategory**: Select appropriate options (e.g., Utilities/Authentication).
    * **Webhook URL**: Leave this field empty for now (the Spring Boot client overrides this setup via code dynamically).
5. Tick the Terms & Conditions box and click **Create**.
6. **Copy the App Token**: The dashboard will instantly display your secure, permanent **Viber Auth Token**.

---

## 🔐 3. Environment Integration

Once both keys are collected, bind them straight into your Spring Boot `application.properties` (or your local `.env` stack configuration):

```properties
# Telegram Gateway Configuration
telegram.bot.token=YOUR_TELEGRAM_TOKEN_HERE

# Viber Gateway Configuration
viber.auth.token=YOUR_VIBER_TOKEN_HERE
viber.bot.sender-name=AhaungZayAuth