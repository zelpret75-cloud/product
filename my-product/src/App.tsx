import { BrowserRouter as Router, Routes, Route } from "react-router-dom";
import ProductList from "./components/ProductList";
import ProductWrite from "./components/ProductWrite";

function App() {
  return (
    <Router>
      <Routes>
        <Route path="/" element={<ProductList />} />
        <Route path="/product/write" element={<ProductWrite />} />
      </Routes>
    </Router>
  );
}

export default App;
