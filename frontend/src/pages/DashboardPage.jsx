import { useEffect, useState } from "react";
import { Link } from "react-router-dom";
import api from "../api/axios";

function DashboardPage() {
  const [stats, setStats] = useState({ totalEmployees: 0 });

  useEffect(() => {
    api
      .get("/employees")
      .then((response) => {
        const employees = response.data?.data || [];
        setStats({ totalEmployees: employees.length });
      })
      .catch(() => setStats({ totalEmployees: 0 }));
  }, []);

  return (
    <div className="container py-4">
      <div className="row g-4">
        <div className="col-md-4">
          <div className="card shadow-sm border-0">
            <div className="card-body">
              <h5 className="card-title">Total Employees</h5>
              <p className="display-6">{stats.totalEmployees}</p>
              <Link className="btn btn-outline-primary btn-sm" to="/employees">
                View All
              </Link>
            </div>
          </div>
        </div>
        <div className="col-md-4">
          <div className="card shadow-sm border-0">
            <div className="card-body">
              <h5 className="card-title">Add Employee</h5>
              <p className="text-muted">Create employee profiles quickly.</p>
              <Link
                className="btn btn-outline-success btn-sm"
                to="/employees/new"
              >
                Add New
              </Link>
            </div>
          </div>
        </div>
        <div className="col-md-4">
          <div className="card shadow-sm border-0">
            <div className="card-body">
              <h5 className="card-title">Search</h5>
              <p className="text-muted">Find employees by name or email.</p>
              <Link className="btn btn-outline-info btn-sm" to="/employees">
                Search Now
              </Link>
            </div>
          </div>
        </div>
      </div>
    </div>
  );
}

export default DashboardPage;
