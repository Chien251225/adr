const express = require('express');
const app = express();
const port = 3000;

app.use(express.json());

const products = [
    { id: 1, title: "iPhone 15", price: 1000, star: 5, image: "https://vcdn-sohoa.vnecdn.net/2023/09/13/iphone-15-pro-finish-select-202309-6n-8631-1694565103.jpg" },
    { id: 2, title: "Samsung S24", price: 900, star: 4, image: "https://images.samsung.com/is/image/samsung/p6pim/vn/2401/galaxy-s24-ultra-titanium-gray-256gb-sm-s928bztqvxx-539311100?$650_519_PNG$" }
];

app.get('/products', (req, res) => { res.json(products); });

app.get('/search', (req, res) => {
    const query = req.query.name.toLowerCase();
    const filtered = products.filter(p => p.title.toLowerCase().includes(query));
    res.json(filtered);
});

app.listen(port, () => { console.log(`Server is running on port ${port}`); });