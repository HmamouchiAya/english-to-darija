import express from "express";
import { translatorController } from "../src/controllers/translatorController.js";

const router = express.Router();

router.get("/", (req, res) => res.sendFile("index.html", { root: "public" }));
router.get("/form", (req, res) => translatorController.showForm(req, res));
router.post("/translate", (req, res) => translatorController.translate(req, res));

export default router;
