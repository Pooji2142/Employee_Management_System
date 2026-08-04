import { useEffect, useState } from "react";
import { Link, useNavigate } from "react-router-dom";
import api from "../api/axios";

function EmployeeListPage() {
  const [employees, setEmployees] = useState([]);
  const [keyword, setKeyword] = useState("");
  const navigate = useNavigate();

  const loadEmployees = async (searchKeyword = "") => {
    try {
      const response = await api.get(
        `/employees/search?keyword=${encodeURIComponent(searchKeyword)}`,
      );
      setEmployees(response.data?.data || []);
    } catch (error) {
      console.error(error);
    }
  };

  useEffect(() => {
    loadEmployees();
  }, []);

  const handleDelete = async (id) => {
    if (!window.confirm("Are you sure you want to delete this employee?"))
      return;

    try {
      await api.delete(`/employees/${id}`);
      loadEmployees(keyword);
    } catch (error) {
      console.error(error);
    }
  };

  return (
    <div className="container py-4">
      <div className="d-flex justify-content-between align-items-center mb-3">
        <h2>Employees</h2>
        <button
          className="btn btn-success"
          onClick={() => navigate("/employees/new")}
        >
          Add Employee
        </button>
      </div>

      <div className="card shadow-sm mb-3">
        <div className="card-body">
          <input
            className="form-control"
            placeholder="Search by name or email"
            value={keyword}
            onChange={(event) => {
              const value = event.target.value;
              setKeyword(value);
              loadEmployees(value);
            }}
          />
        </div>
      </div>

      <div className="card shadow-sm">
        <div className="card-body">
          <table className="table table-hover">
            <thead>
              <tr>
                <th>Name</th>
                <th>Email</th>
                <th>Department</th>
                <th>Position</th>
                <th>Salary</th>
                <th>Actions</th>
              </tr>
            </thead>
            <tbody>
              {employees.map((employee) => (
                <tr key={employee.id}>
                  <td>
                    {employee.firstName} {employee.lastName}
                  </td>
                  <td>{employee.email}</td>
                  <td>{employee.department}</td>
                  <td>{employee.position}</td>
                  <td>{employee.salary}</td>
                  <td>
                    <Link
                      className="btn btn-sm btn-outline-primary me-2"
                      to={`/employees/edit/${employee.id}`}
                    >
                      Edit
                    </Link>
                    <button
                      className="btn btn-sm btn-outline-danger"
                      onClick={() => handleDelete(employee.id)}
                    >
                      Delete
                    </button>
                  </td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      </div>
    </div>
  );
}

export default EmployeeListPage;
