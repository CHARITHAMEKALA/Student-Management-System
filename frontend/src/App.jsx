import { useEffect, useState } from "react";
import {
  LayoutDashboard, Users, GraduationCap, BookOpen,
  ClipboardCheck, Award, LogOut, Search, Plus,
  Pencil, Trash2, X, Menu, ShieldCheck
} from "lucide-react";
import "./App.css";

const API = "http://localhost:8090";

const MODULES = {
  Students: {
    path: "/students",
    icon: Users,
    fields: [
      ["name", "Student Name"],
      ["email", "Email Address"],
      ["phone", "Phone Number"],
      ["department", "Department"],
      ["year", "Academic Year"]
    ]
  },
  Faculty: {
    path: "/faculties",
    icon: GraduationCap,
    fields: [
      ["name", "Faculty Name"],
      ["email", "Email Address"],
      ["phone", "Phone Number"],
      ["department", "Department"],
      ["designation", "Designation"],
      ["subject", "Subject"]
    ]
  },
  Courses: {
    path: "/courses",
    icon: BookOpen,
    fields: [
      ["courseCode", "Course Code"],
      ["courseName", "Course Name"],
      ["description", "Description"],
      ["department", "Department"],
      ["credits", "Credits"],
      ["facultyName", "Faculty Name"]
    ]
  },
  Attendance: {
    path: "/attendance",
    icon: ClipboardCheck,
    fields: [
      ["studentId", "Student ID"],
      ["studentName", "Student Name"],
      ["courseCode", "Course Code"],
      ["attendanceDate", "Attendance Date"],
      ["status", "Status"]
    ]
  },
  Results: {
    path: "/results",
    icon: Award,
    fields: [
      ["studentId", "Student ID"],
      ["studentName", "Student Name"],
      ["courseCode", "Course Code"],
      ["examName", "Exam Name"],
      ["totalMarks", "Total Marks"],
      ["obtainedMarks", "Obtained Marks"],
      ["grade", "Grade"],
      ["resultDate", "Result Date"]
    ]
  }
};

const ADMIN_MODULES = Object.keys(MODULES);
const FACULTY_MODULES = ["Students", "Courses", "Attendance", "Results"];
const STUDENT_MODULES = ["Courses"];

function getRoleFromToken(token) {
  try {
    const payload = JSON.parse(
      atob(token.split(".")[1].replace(/-/g, "+").replace(/_/g, "/"))
    );
    return payload.role || "STUDENT";
  } catch {
    return "STUDENT";
  }
}

async function readResponse(response) {
  const text = await response.text();
  let data = {};

  try {
    data = text ? JSON.parse(text) : {};
  } catch {
    data = text;
  }

  if (!response.ok) {
    throw new Error(
      typeof data === "string"
        ? data || `Request failed: ${response.status}`
        : data.message || `Request failed: ${response.status}`
    );
  }

  return data;
}

function App() {
  const [user, setUser] = useState(() => {
    const token = localStorage.getItem("sms_token");

    if (!token) return null;

    return {
      token,
      name: localStorage.getItem("sms_name") || "",
      email: localStorage.getItem("sms_email") || "",
      role: localStorage.getItem("sms_role") || getRoleFromToken(token)
    };
  });

  const [activePage, setActivePage] = useState("Dashboard");
  const [records, setRecords] = useState([]);
  const [enrolledCourseIds, setEnrolledCourseIds] = useState([]);
  const [counts, setCounts] = useState({});
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState("");
  const [search, setSearch] = useState("");
  const [showForm, setShowForm] = useState(false);
  const [editing, setEditing] = useState(null);
  const [formData, setFormData] = useState({});
  const [mobileMenu, setMobileMenu] = useState(false);

  const [showRegister, setShowRegister] = useState(false);
  const [saveDetails, setSaveDetails] = useState(
    localStorage.getItem("sms_saved_email") !== null
  );

  const role = (user?.role || "").replace("ROLE_", "").toUpperCase();

  const allowedModules =
    role === "ADMIN" ? ADMIN_MODULES :
    role === "FACULTY" ? FACULTY_MODULES :
    STUDENT_MODULES;

  const canManage = (module) =>
    role === "ADMIN" ||
    (role === "FACULTY" &&
      ["Attendance", "Results"].includes(module));

  const request = async (url, options = {}) => {
    if (!user?.token) {
      throw new Error("Please login again.");
    }

    const response = await fetch(`${API}${url}`, {
      ...options,
      headers: {
        "Content-Type": "application/json",
        Authorization: `Bearer ${user.token}`,
        ...options.headers
      }
    });

    return readResponse(response);
  };

  const loadModule = async (module) => {
    setLoading(true);
    setError("");

    try {
      const data = await request(MODULES[module].path);
      setRecords(Array.isArray(data) ? data : []);

      if (module === "Courses" && role === "STUDENT") {
        const enrollments = await request("/courses/enrollments/my");

        setEnrolledCourseIds(
          Array.isArray(enrollments)
            ? enrollments.map((item) => Number(item.courseId))
            : []
        );
      }
    } catch (err) {
      setRecords([]);
      setError(err.message);
    } finally {
      setLoading(false);
    }
  };

  const enrollInCourse = async (courseId) => {
    setError("");

    try {
      await request(`/courses/enrollments/${courseId}`, {
        method: "POST"
      });

      setEnrolledCourseIds((previous) =>
        previous.includes(Number(courseId))
          ? previous
          : [...previous, Number(courseId)]
      );

      alert("Course enrolled successfully!");
    } catch (err) {
      setError(err.message || "Unable to enroll in this course.");
    }
  };

  const loadDashboard = async () => {
    const result = {};

    await Promise.all(
      allowedModules.map(async (module) => {
        try {
          const data = await request(MODULES[module].path);
          result[module] = Array.isArray(data) ? data.length : 0;
        } catch {
          result[module] = 0;
        }
      })
    );

    setCounts(result);
  };

  useEffect(() => {
    if (!user) return;

    if (activePage === "Dashboard") {
      loadDashboard();
    } else if (allowedModules.includes(activePage)) {
      loadModule(activePage);
    }
  }, [user, activePage]);

  const openAddForm = () => {
    setEditing(null);
    setFormData({});
    setShowForm(true);
  };

  const openEditForm = (record) => {
    setEditing(record.id);
    setFormData(record);
    setShowForm(true);
  };

  const saveRecord = async (e) => {
    e.preventDefault();

    try {
      const module = activePage;
      const config = MODULES[module];
      const body = { ...formData };

      config.fields.forEach(([field]) => {
        if (
          ["year", "credits", "studentId", "totalMarks", "obtainedMarks"]
            .includes(field) && body[field] !== ""
        ) {
          body[field] = Number(body[field]);
        }
      });

      await request(
        editing ? `${config.path}/${editing}` : config.path,
        {
          method: editing ? "PUT" : "POST",
          body: JSON.stringify(body)
        }
      );

      setShowForm(false);
      setFormData({});
      setEditing(null);

      await loadModule(module);
      await loadDashboard();
    } catch (err) {
      setError(err.message);
    }
  };

  const deleteRecord = async (id) => {
    if (!window.confirm("Are you sure you want to delete this record?")) {
      return;
    }

    try {
      await request(`${MODULES[activePage].path}/${id}`, {
        method: "DELETE"
      });

      await loadModule(activePage);
      await loadDashboard();
    } catch (err) {
      setError(err.message);
    }
  };

  const logout = () => {
    localStorage.removeItem("sms_token");
    localStorage.removeItem("sms_name");
    localStorage.removeItem("sms_email");
    localStorage.removeItem("sms_role");

    setUser(null);
    setRecords([]);
    setCounts({});
    setActivePage("Dashboard");
    setError("");
    setShowRegister(false);
  };

  const login = async (e) => {
    e.preventDefault();
    setError("");
    setLoading(true);

    const email = e.target.email.value.trim();
    const password = e.target.password.value;

    try {
      const response = await fetch(`${API}/auth/login`, {
        method: "POST",
        headers: {
          "Content-Type": "application/json"
        },
        body: JSON.stringify({ email, password })
      });

      const data = await readResponse(response);

      if (!data.token) {
        throw new Error("Login token not received.");
      }

      const loginRole = (
        data.role || getRoleFromToken(data.token)
      ).replace("ROLE_", "").toUpperCase();

      localStorage.setItem("sms_token", data.token);
      localStorage.setItem("sms_name", data.name || "");
      localStorage.setItem("sms_email", data.email || email);
      localStorage.setItem("sms_role", loginRole);

      if (saveDetails) {
        localStorage.setItem("sms_saved_email", email);
      } else {
        localStorage.removeItem("sms_saved_email");
      }

      setUser({
        token: data.token,
        name: data.name || "",
        email: data.email || email,
        role: loginRole
      });

      setActivePage("Dashboard");
      setError("");
    } catch (err) {
      setError(err.message || "Unable to connect to server.");
    } finally {
      setLoading(false);
    }
  };

  const register = async (e) => {
    e.preventDefault();
    setError("");
    setLoading(true);

    const name = e.target.name.value.trim();
    const email = e.target.email.value.trim();
    const password = e.target.password.value;
    const confirmPassword = e.target.confirmPassword.value;

    if (password !== confirmPassword) {
      setError("Passwords do not match.");
      setLoading(false);
      return;
    }

    try {
      const response = await fetch(`${API}/auth/register`, {
        method: "POST",
        headers: {
          "Content-Type": "application/json"
        },
        body: JSON.stringify({
          name,
          email,
          password,
          role: "STUDENT"
        })
      });

      await readResponse(response);

      setShowRegister(false);
      setError("");
      alert("Registration successful! Please login.");
    } catch (err) {
      setError(err.message || "Registration failed.");
    } finally {
      setLoading(false);
    }
  };

  if (!user) {
    return (
      <div className="login-page">
        <div className="login-card">
          <div className="login-logo">
            <GraduationCap size={38} />
          </div>

          <h1>Student Management</h1>

          <p className="login-subtitle">
            {showRegister
              ? "Create your new account"
              : "Sign in to access your dashboard"}
          </p>

          {error && <div className="error-message">{error}</div>}

          {showRegister ? (
            <form onSubmit={register}>
              <label>Full Name</label>
              <input
                name="name"
                type="text"
                placeholder="Enter your full name"
                autoComplete="name"
                required
              />

              <label>Email Address</label>
              <input
                name="email"
                type="email"
                placeholder="Enter your email"
                autoComplete="email"
                required
              />

              <label>Create Password</label>
              <input
                name="password"
                type="password"
                placeholder="Create your password"
                autoComplete="new-password"
                required
              />

              <label>Confirm Password</label>
              <input
                name="confirmPassword"
                type="password"
                placeholder="Confirm your password"
                autoComplete="new-password"
                required
              />

              <button
                className="primary-btn login-btn"
                type="submit"
                disabled={loading}
              >
                {loading ? "Creating account..." : "Register"}
              </button>

              <p className="login-subtitle">
                Already have an account?{" "}
                <button
                  type="button"
                  className="text-btn"
                  onClick={() => {
                    setShowRegister(false);
                    setError("");
                  }}
                >
                  Login
                </button>
              </p>
            </form>
          ) : (
            <form onSubmit={login}>
              <label>Email Address</label>
              <input
                name="email"
                type="email"
                placeholder="Enter your email"
                defaultValue={localStorage.getItem("sms_saved_email") || ""}
                autoComplete="username"
                required
              />

              <label>Password</label>
              <input
                name="password"
                type="password"
                placeholder="Enter your password"
                autoComplete="current-password"
                required
              />

              <label className="save-login-label">
                <input
                  type="checkbox"
                  checked={saveDetails}
                  onChange={(e) => {
                    setSaveDetails(e.target.checked);

                    if (!e.target.checked) {
                      localStorage.removeItem("sms_saved_email");
                    }
                  }}
                />
                Save Login Details
              </label>

              <button
                className="primary-btn login-btn"
                type="submit"
                disabled={loading}
              >
                {loading ? "Signing in..." : "Login"}
              </button>

              <p className="login-subtitle">
                New user?{" "}
                <button
                  type="button"
                  className="text-btn"
                  onClick={() => {
                    setShowRegister(true);
                    setError("");
                  }}
                >
                  Create Account
                </button>
              </p>
            </form>
          )}

          <p className="login-footer">
            Student Management System
          </p>
        </div>
      </div>
    );
  }

  const currentConfig = MODULES[activePage];

  const filteredRecords = records.filter((record) =>
    Object.values(record).some((value) =>
      String(value ?? "").toLowerCase().includes(search.toLowerCase())
    )
  );

  return (
    <div className="app-layout">
      <aside className={`sidebar ${mobileMenu ? "sidebar-open" : ""}`}>
        <div className="brand">
          <div className="brand-icon"><GraduationCap /></div>
          <div>
            <h2>Student MS</h2>
            <span>Management System</span>
          </div>
        </div>

        <div className="menu-label">MAIN MENU</div>

        <button
          className={`nav-item ${activePage === "Dashboard" ? "active" : ""}`}
          onClick={() => {
            setActivePage("Dashboard");
            setMobileMenu(false);
          }}
        >
          <LayoutDashboard size={19} /> Dashboard
        </button>

        {allowedModules.map((module) => {
          const Icon = MODULES[module].icon;

          return (
            <button
              key={module}
              className={`nav-item ${activePage === module ? "active" : ""}`}
              onClick={() => {
                setActivePage(module);
                setSearch("");
                setMobileMenu(false);
              }}
            >
              <Icon size={19} /> {module}
            </button>
          );
        })}

        <div className="sidebar-bottom">
          <div className="profile-box">
            <div className="profile-avatar">
              <ShieldCheck size={20} />
            </div>
            <div className="profile-info">
              <strong>{user.name || user.email}</strong>
              <span>{user.email}</span>
            </div>
          </div>

          <button className="logout-btn" onClick={logout}>
            <LogOut size={19} /> Logout
          </button>
        </div>
      </aside>

      <main className="main-content">
        <header className="topbar">
          <button
            className="mobile-menu-btn"
            onClick={() => setMobileMenu(!mobileMenu)}
          >
            <Menu />
          </button>

          <div>
            <h2>{activePage}</h2>
            <p>Welcome to your {role.toLowerCase()} dashboard</p>
          </div>

          <div className="topbar-user">
            <span className="role-badge">
              {user.name || user.email}
            </span>
            <div className="top-avatar">
              {(user.name || user.email).charAt(0).toUpperCase()}
            </div>
          </div>
        </header>

        <section className="page-content">
          {error && (
            <div className="error-message">
              {error}
              <button onClick={() => setError("")}>
                <X size={16} />
              </button>
            </div>
          )}

          {activePage === "Dashboard" ? (
            <>
              <div className="welcome-section">
                <div>
                  <h1>
                    Hello, {user.name || (
                      role === "ADMIN" ? "Administrator" :
                      role === "FACULTY" ? "Faculty Member" : "Student"
                    )}!
                  </h1>
                  <p>
                    Here's an overview of your academic management system.
                  </p>
                </div>
                <div className="welcome-icon">
                  <GraduationCap size={42} />
                </div>
              </div>

              <div className="stats-grid">
                {allowedModules.map((module) => {
                  const Icon = MODULES[module].icon;

                  return (
                    <div className="stat-card" key={module}>
                      <div className="stat-icon"><Icon size={23} /></div>
                      <div>
                        <p>Total {module}</p>
                        <h2>{counts[module] ?? 0}</h2>
                      </div>
                    </div>
                  );
                })}
              </div>

              <div className="dashboard-panel">
                <h3>Quick Access</h3>
                <div className="quick-grid">
                  {allowedModules.map((module) => {
                    const Icon = MODULES[module].icon;

                    return (
                      <button
                        className="quick-card"
                        key={module}
                        onClick={() => setActivePage(module)}
                      >
                        <Icon size={25} />
                        <span>{module}</span>
                        <small>Manage {module.toLowerCase()}</small>
                      </button>
                    );
                  })}
                </div>
              </div>
            </>
          ) : currentConfig ? (
            <>
              <div className="module-heading">
                <div>
                  <h1>{activePage} Management</h1>
                  <p>
                    View and manage {activePage.toLowerCase()} records.
                  </p>
                </div>

                {canManage(activePage) && (
                  <button className="primary-btn" onClick={openAddForm}>
                    <Plus size={18} /> Add {activePage}
                  </button>
                )}
              </div>

              <div className="table-panel">
                <div className="table-toolbar">
                  <h3>{activePage} List</h3>
                  <div className="search-box">
                    <Search size={18} />
                    <input
                      value={search}
                      onChange={(e) => setSearch(e.target.value)}
                      placeholder={`Search ${activePage.toLowerCase()}...`}
                    />
                  </div>
                </div>

                {loading ? (
                  <p className="empty-message">Loading...</p>
                ) : filteredRecords.length === 0 ? (
                  <p className="empty-message">No records found.</p>
                ) : (
                  <div className="table-scroll">
                    <table>
                      <thead>
                        <tr>
                          <th>ID</th>
                          {currentConfig.fields.map(([field, label]) => (
                            <th key={field}>{label}</th>
                          ))}
                          {canManage(activePage) && <th>Actions</th>}
                          {role === "STUDENT" && activePage === "Courses" && (
                            <th>Enrollment</th>
                          )}
                        </tr>
                      </thead>

                      <tbody>
                        {filteredRecords.map((record) => (
                          <tr key={record.id}>
                            <td>{record.id}</td>

                            {currentConfig.fields.map(([field]) => (
                              <td key={field}>
                                {record[field] ?? "-"}
                              </td>
                            ))}

                            {canManage(activePage) && (
                              <td>
                                <div className="action-buttons">
                                  <button
                                    className="edit-btn"
                                    onClick={() => openEditForm(record)}
                                    title="Edit"
                                  >
                                    <Pencil size={16} />
                                  </button>

                                  <button
                                    className="delete-btn"
                                    onClick={() => deleteRecord(record.id)}
                                    title="Delete"
                                  >
                                    <Trash2 size={16} />
                                  </button>
                                </div>
                              </td>
                            )}

                            {role === "STUDENT" && activePage === "Courses" && (
                              <td>
                                {enrolledCourseIds.includes(Number(record.id)) ? (
                                  <span>Enrolled ✓</span>
                                ) : (
                                  <button
                                    className="primary-btn"
                                    onClick={() => enrollInCourse(record.id)}
                                  >
                                    Enroll
                                  </button>
                                )}
                              </td>
                            )}
                          </tr>
                        ))}
                      </tbody>
                    </table>
                  </div>
                )}
              </div>

              {showForm && (
                <div className="modal-overlay">
                  <div className="form-modal">
                    <div className="modal-header">
                      <div>
                        <h2>{editing ? "Edit" : "Add"} {activePage}</h2>
                        <p>Enter the details below.</p>
                      </div>

                      <button
                        className="close-btn"
                        onClick={() => setShowForm(false)}
                      >
                        <X />
                      </button>
                    </div>

                    <form onSubmit={saveRecord}>
                      <div className="form-grid">
                        {currentConfig.fields.map(([field, label]) => (
                          <div className="form-group" key={field}>
                            <label>{label}</label>

                            {field === "status" ? (
                              <select
                                value={formData[field] ?? ""}
                                onChange={(e) =>
                                  setFormData({
                                    ...formData,
                                    [field]: e.target.value
                                  })
                                }
                                required
                              >
                                <option value="">Select Status</option>
                                <option value="Present">Present</option>
                                <option value="Absent">Absent</option>
                              </select>
                            ) : (
                              <input
                                type={
                                  field.toLowerCase().includes("date")
                                    ? "date"
                                    : "text"
                                }
                                value={formData[field] ?? ""}
                                onChange={(e) =>
                                  setFormData({
                                    ...formData,
                                    [field]: e.target.value
                                  })
                                }
                                required={field !== "description"}
                              />
                            )}
                          </div>
                        ))}
                      </div>

                      <div className="modal-actions">
                        <button
                          type="button"
                          className="cancel-btn"
                          onClick={() => setShowForm(false)}
                        >
                          Cancel
                        </button>

                        <button className="primary-btn" type="submit">
                          {editing ? "Update" : "Save"} Record
                        </button>
                      </div>
                    </form>
                  </div>
                </div>
              )}
            </>
          ) : null}
        </section>
      </main>
    </div>
  );
}

export default App;
