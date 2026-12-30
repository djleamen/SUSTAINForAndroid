# 🌱 SUSTAIN: The Environmentally-Friendly AI 🌱
SUSTAIN app for Android, built using Kotlin

<picture>
  <source srcset="https://raw.githubusercontent.com/djleamen/SUSTAIN/main/application/assets/SUSTAINOriginalWhiteTransparentCropped.png" media="(prefers-color-scheme: dark)">
  <img src="https://raw.githubusercontent.com/djleamen/SUSTAIN/main/application/assets/SUSTAINOriginalBlackTransparentCropped.png" alt="SUSTAIN logo">
</picture>

## Overview
SUSTAIN is an environmentally-friendly, token-optimized AI wrapper designed to reduce compute costs and increase productivity. By filtering out irrelevant words and phrases from prompts, SUSTAIN aims to minimize the number of tokens sent to and received from the AI, saving energy and boosting performance.

Our mission is to deliver a sustainable, high-efficiency alternative to major large language models (LLMs) while maintaining powerful AI-driven results.🔋

---

## Why SUSTAIN?

### **Environmental Sustainability**
- Traditional AI systems expend significant energy processing large amounts of token data, much of which is redundant or irrelevant (e.g., greetings, fillers, politeness).
- SUSTAIN significantly reduces token usage, minimizing the carbon footprint of AI queries.
- By promoting shorter, optimized inputs and outputs, SUSTAIN contributes to a greener AI ecosystem.

### **Enhanced Productivity**
- Get results faster with condensed, actionable responses.
- Eliminate unnecessary verbose outputs by default, with the option to expand details when needed.

SUSTAIN is a powerful, straight-to-the-point professional AI assistant.


---

## Status

This app is an early prototype. It has one screen with a question box and an answer, and **the token optimization, local math and eco-feedback described above aren't in it yet**. Those features are in the [desktop](https://github.com/djleamen/SUSTAIN) and [web](https://github.com/djleamen/SUSTAINWebApp) apps.

It can't get answers yet either. `MainActivity.kt` calls OpenAI's older completions endpoint with a placeholder API key and no model name.

## Run it

Open the folder in Android Studio and run the `app` configuration. You need the Android 15 SDK (API 35), and a device or emulator with Android 7.0 (API 24) or newer.

Don't put a real API key in `MainActivity.kt`: anyone with the app can extract it. Send requests through a server instead.

## Next steps

- [ ] Send messages through the SUSTAIN backend, for token optimization and local math
- [ ] Show token, power and CO₂ savings

---

## Contributing
To contribute:
1. Fork the repository.
2. Create a new branch for your feature or fix.
3. Submit a pull request.

---

## Contact
For questions or suggestions, feel free to reach out to us:
- **Project Team:**
   - Klein Cafa kleinlester.cafa@ontariotechu.net
   - Tomasz Puzio tomasz.puzio@ontariotechu.net
   - DJ Leamen dj.leamen@ontariotechu.net
   - Juliana Losada Prieto juliana.losadaprieto@ontariotechu.net

---

## Links
[Try it out!](https://sustainai.ca)

[GitHub (Desktop)](https://github.com/djleamen/SUSTAIN)

[GitHub (Web)](https://github.com/Tomasz0720/SUSTAINWebApp)

[GitHub iOS](https://github.com/cafakleinn/SUSTAINForiOS)

[GitHub Android](https://github.com/Tomasz0720/SUSTAINForAndroid)


Let’s build a more sustainable AI future together!
