import { ApiClient } from "../services/apiClient.js";

export class TranslatorController {
    showForm(req, res) {
        res.render("form");
    }

    async translate(req, res) {
        const { text, targetLanguage } = req.body;
        if (!text) return res.send("Invalid request");

        const api = new ApiClient();
        const response = await api.translate(text, targetLanguage || "Darija");

        res.render("result", { response });
    }
}

export const translatorController = new TranslatorController();
