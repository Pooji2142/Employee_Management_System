import { useEffect, useState } from "react";
import { useNavigate, useParams } from "react-router-dom";
import api from "../api/axios";

function EmployeeFormPage() {
  const { id } = useParams();
  const navigate = useNavigate();
  const isEditMode = Boolean(id);

  const [formData, setFormData] = useState({
    firstName: "",
    lastName: "",
    email: "",
    department: "",
    position: "",
    salary: "",
  });
  const [errors, setErrors] = useState({});
  const [submitMessage, setSubmitMessage] = useState("");

  useEffect(() => {
    if (!isEditMode) return;

    api
      .get(`/employees/${id}`)
      .then((response) => {
        setFormData(response.data?.data || formData);
      })
      .catch((error) => {
        console.error(error);
      });
  }, [id]);

  const handleChange = (event) => {
    setFormData({ ...formData, [event.target.name]: event.target.value });
  };

  const validate = () => {
    const validationErrors = {};
    if (!formData.firstName.trim())
      validationErrors.firstName = "First name is required";
    if (!formData.lastName.trim())
      validationErrors.lastName = "Last name is required";
    if (!formData.email.trim()) validationErrors.email = "Email is required";
    if (!formData.department.trim())
      validationErrors.department = "Department is required";
    if (!formData.position.trim())
      validationErrors.position = "Position is required";
    if (!formData.salary.trim()) validationErrors.salary = "Salary is required";
    return validationErrors;
  };

  const handleSubmit = async (event) => {
    event.preventDefault();
    const validationErrors = validate();
    setErrors(validationErrors);

    if (Object.keys(validationErrors).length > 0) {
      return;
    }

    try {
      if (isEditMode) {
        await api.put(`/employees/${id}`, formData);
      } else {
        await api.post("/employees", formData);
      }
      setSubmitMessage(
        isEditMode
          ? "Employee updated successfully"
          : "Employee created successfully",
      );
      setTimeout(() => navigate("/employees"), 600);
    } catch (error) {
      const backendErrors = error.response?.data?.errors || {};
      setErrors(backendErrors);
      setSubmitMessage(error.response?.data?.message || "Request failed");
    }
  };

  return (
    <div className="container py-4">
      <div className="row justify-content-center">
        <div className="col-lg-8">
          <div className="card shadow-sm">
            <div className="card-body p-4">
              <h2>{isEditMode ? "Edit Employee" : "Add Employee"}</h2>
              <form onSubmit={handleSubmit}>
                <div className="row g-3">
                  <div className="col-md-6">
                    <label className="form-label">First Name</label>
                    <input
                      className="form-control"
                      name="firstName"
                      value={formData.firstName}
                      onChange={handleChange}
                    />
                    {errors.firstName && (
                      <small className="text-danger">{errors.firstName}</small>
                    )}
                  </div>
                  <div className="col-md-6">
                    <label className="form-label">Last Name</label>
                    <input
                      className="form-control"
                      name="lastName"
                      value={formData.lastName}
                      onChange={handleChange}
                    />
                    {errors.lastName && (
                      <small className="text-danger">{errors.lastName}</small>
                    )}
                  </div>
                  <div className="col-md-6">
                    <label className="form-label">Email</label>
                    <input
                      className="form-control"
                      type="email"
                      name="email"
                      value={formData.email}
                      onChange={handleChange}
                    />
                    {errors.email && (
                      <small className="text-danger">{errors.email}</small>
                    )}
                  </div>
                  <div className="col-md-6">
                    <label className="form-label">Department</label>
                    <input
                      className="form-control"
                      name="department"
                      value={formData.department}
                      onChange={handleChange}
                    />
                    {errors.department && (
                      <small className="text-danger">{errors.department}</small>
                    )}
                  </div>
                  <div className="col-md-6">
                    <label className="form-label">Position</label>
                    <input
                      className="form-control"
                      name="position"
                      value={formData.position}
                      onChange={handleChange}
                    />
                    {errors.position && (
                      <small className="text-danger">{errors.position}</small>
                    )}
                  </div>
                  <div className="col-md-6">
                    <label className="form-label">Salary</label>
                    <input
                      className="form-control"
                      name="salary"
                      value={formData.salary}
                      onChange={handleChange}
                    />
                    {errors.salary && (
                      <small className="text-danger">{errors.salary}</small>
                    )}
                  </div>
                </div>

                {submitMessage && (
                  <div className="alert alert-success mt-3">
                    {submitMessage}
                  </div>
                )}

                <div className="mt-4 d-flex gap-2">
                  <button className="btn btn-primary" type="submit">
                    {isEditMode ? "Update Employee" : "Create Employee"}
                  </button>
                  <button
                    className="btn btn-outline-secondary"
                    type="button"
                    onClick={() => navigate("/employees")}
                  >
                    Cancel
                  </button>
                </div>
              </form>
            </div>
          </div>
        </div>
      </div>
    </div>
  );
}

export default EmployeeFormPage;
