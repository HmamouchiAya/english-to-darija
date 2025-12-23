import fetch from "node-fetch";
import { config } from "../../config/config.js";

export class ApiClient {
    constructor() {
        this.apiUrl = config.apiUrl;
    }

    async translate(text, targetLanguage = "Darija") {
        try {
            console.log(this.apiUrl);
            const response = await fetch(this.apiUrl, {
                method: "POST",
                headers: { "Content-Type": "application/json" },
                body: JSON.stringify({ text, targetLanguage })
            });
            if (!response.ok) throw new Error("Failed to connect to API");
            return await response.json();
        } catch (err) {
            return { error: err.message };
        }
    }
}
