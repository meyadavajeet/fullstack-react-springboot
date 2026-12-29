import PageHeading from "./PageHeading";
import ProductListings from "./ProductListings";
import apiClient from "../../api/apiClient";
import { useLoaderData } from "react-router-dom";

export default function Home() {
  const products = useLoaderData(); // Fetch products using loader
  return (
    <div className="max-w-6xl mx-auto px-6 py-">
      <PageHeading title="Explore Aj Stickers!">
        Add a touch of creativity to your space with our wide range of fun and
        unique stickers. Perfect for any occasion!
      </PageHeading>
      <ProductListings products={products} />
    </div>
  );
}

// eslint-disable-next-line react-refresh/only-export-components
export async function productsLoader() {
  try {
    const response = await apiClient.get("/products"); // Axios GET Request
    return response.data;
  } catch (error) {
    throw new Response(
      error.message || "Failed to fetch products. Please try again.",
      { status: error.status || 500 },
    );
  }
}
