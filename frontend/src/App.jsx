import { useState } from "react";
import api from "./services/api";

function App() {
  const [urls, setUrls] = useState("");
  const [response, setResponse] = useState(null);
  const [loading, setLoading] = useState(false);

  const createJob = async () => {
    try {
      setLoading(true);

      const urlList = urls
        .split("\n")
        .map((url) => url.trim())
        .filter((url) => url !== "");

      const res = await api.post("/jobs", {
        urls: urlList,
      });

      setResponse(res.data);
    } catch (error) {
      console.error(error);
      alert("Failed to create job");
    } finally {
      setLoading(false);
    }
  };

  return (
    <div
      style={{
        maxWidth: "900px",
        margin: "30px auto",
        padding: "20px",
      }}
    >
      <h1>XML Processing Dashboard</h1>

      <textarea
        rows="10"
        style={{
          width: "100%",
          padding: "10px",
          marginTop: "20px",
        }}
        placeholder="Enter one XML URL per line"
        value={urls}
        onChange={(e) => setUrls(e.target.value)}
      />

      <button
        onClick={createJob}
        disabled={loading}
        style={{
          marginTop: "20px",
          padding: "10px 20px",
        }}
      >
        {loading ? "Creating..." : "Create Job"}
      </button>

      {response && (
        <div
          style={{
            marginTop: "30px",
            border: "1px solid #ccc",
            padding: "20px",
          }}
        >
          <h3>Job Created</h3>

          <p>
            <strong>ID:</strong> {response.id}
          </p>

          <p>
            <strong>Status:</strong> {response.status}
          </p>

          <p>
            <strong>Total URLs:</strong> {response.totalUrls}
          </p>
        </div>
      )}
    </div>
  );
}

export default App;