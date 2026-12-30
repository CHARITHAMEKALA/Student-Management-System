import Header from "./Header";
import Footer from "./Footer";
import StudentList from "./StudentList";
import StudentDetails from "./StudentDetails";

function Day15Practice() {
  return (
    <div>
      <Header />

      <main>
        <h2>Day-15 React Components</h2>
        <p>Learning reusable and composable React components.</p>

        <StudentList />

        <StudentDetails
          studentId={101}
          name="Charitha"
          department="ECE"
          marks={90}
        />
      </main>

      <Footer />
    </div>
  );
}

export default Day15Practice;