const Note=require('./models/Note');
const express = require('express');
const mongoose = require('mongoose');
const cors = require('cors');
require('dotenv').config();
const app = express();
const PORT = process.env.PORT || 5000;

app.use(cors());
app.use(express.json());

mongoose.connect(process.env.MONGO_URI)
    .then(() => console.log('Cloud Database Connected'))
    .catch((err) => console.log('Database connection error:', err));

app.get('/', (req, res) => {
    res.send('API is live and Cloud Connected');
});





app.get('/api/notes', async (req, res) => {
    try {
        const notes = await Note.find();
        res.json(notes);
    } catch (err) {
        res.status(500).json({ error: err.message });
    }
});

app.post('/api/notes', async (req, res) => {
    try {
        const { title, description } = req.body;
        
        const newNote = new Note({
            title: title,
            description: description
        });

        const savedNote = await newNote.save();
        res.status(201).json(savedNote);
        console.log("New note saved to Cloud! ");
    } catch (err) {
        res.status(500).json({ error: err.message });
    }
});



app.delete('/api/notes/:id', async (req, res) => {
    try {
    
        const deletedNote = await Note.findByIdAndDelete(req.params.id);
        
        if (!deletedNote) {
            return res.status(404).json({ message: "Note not found" });
        }

        console.log("Note deleted from Cloud!");
        res.status(200).json({ message: "Note deleted successfully" });
    } catch (err) {
        res.status(500).json({ error: err.message });
    }
});



app.listen(PORT, () => {
    console.log(`Server is running on port: ${PORT}`);
});
