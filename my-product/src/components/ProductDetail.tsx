import React, { useEffect, useState } from "react";
import { useParams, useNavigate } from "react-router-dom";
import { productApi } from "../api/axiosInstance";
import type { ProductDto } from "../types/product";

const ProductDetail: React.FC = () => {
  const { num } = useParams<{ num: string }>();
  const navigate = useNavigate();
  const [product, setProduct] = useState<ProductDto | null>(null);

  useEffect(() => {
    if (num) {
      productApi;
    }
  }, [num]);
};
