
import react from "@vitejs/plugin-react";
import { defineConfig } from "vite";
import { fileURLToPath } from "node:url";

const projectRoot = fileURLToPath(new URL("../", import.meta.url));

export default defineConfig({
  root: projectRoot,

  plugins: [
    react(),
    {
      name: "move-frontend-entry",
      generateBundle(_, bundle) {
        const page = bundle["frontend/index.html"];

        if (page) {
          delete bundle["frontend/index.html"];
          page.fileName = "index.html";
          bundle["index.html"] = page;
        }
      },
    },
  ],

  resolve: {
    dedupe: ["react", "react-dom"],

    alias: [
      {
        find: "react/jsx-runtime",
        replacement: fileURLToPath(
          new URL("./node_modules/react/jsx-runtime.js", import.meta.url)
        ),
      },
      {
        find: "react/jsx-dev-runtime",
        replacement: fileURLToPath(
          new URL("./node_modules/react/jsx-dev-runtime.js", import.meta.url)
        ),
      },
      {
        find: "react-dom/client",
        replacement: fileURLToPath(
          new URL("./node_modules/react-dom/client.js", import.meta.url)
        ),
      },
      {
        find: "react-dom",
        replacement: fileURLToPath(
          new URL("./node_modules/react-dom/index.js", import.meta.url)
        ),
      },
      {
        find: "react",
        replacement: fileURLToPath(
          new URL("./node_modules/react/index.js", import.meta.url)
        ),
      },
    ],
  },

  server: {
    fs: {
      allow: [projectRoot],
    },
  },

  build: {
    outDir: fileURLToPath(new URL("./dist/", import.meta.url)),

    rollupOptions: {
      input: {
        main: fileURLToPath(
          new URL("./index.html", import.meta.url)
        ),

        day14: fileURLToPath(
          new URL(
            "../WTN-FullStack-Practice/Day-14-React-Components-and-Props/index.html",
            import.meta.url
          )
        ),

        day15: fileURLToPath(
          new URL(
            "../WTN-FullStack-Practice/Day-15-React-Component-Composition/index.html",
            import.meta.url
          )
        ),

        day16: fileURLToPath(
          new URL(
            "../WTN-FullStack-Practice/Day-16-React-Events-Refs-Lifecycle/index.html",
            import.meta.url
          )
        ),

        day17: fileURLToPath(
          new URL(
            "../WTN-FullStack-Practice/Day-17-Composable-Components-and-Form-Handling/index.html",
            import.meta.url
          )
        ),
      },
    },
  },
});
