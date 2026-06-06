const express = require('express');
const dotenv = require('dotenv');
dotenv.config();
const app = express();
app.use(express.json());
const port = process.env.PORT || 3000;
app.get('/', (req, res) => res.send('Motion Cart Backend — Server running ✅'));
// health route for render
app.get('/health', (req, res) => res.json({status: 'ok'}));
app.listen(port, () => console.log(`Server listening on port ${port}`));
