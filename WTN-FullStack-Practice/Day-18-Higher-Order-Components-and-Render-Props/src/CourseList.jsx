function CourseList({ courses }) {
  return (
    <div>
      <h2>Course List</h2>

      {courses.map((course) => (
        <p key={course.courseId}>
          {course.courseId} - {course.courseName}
        </p>
      ))}
    </div>
  );
}

export default CourseList;
