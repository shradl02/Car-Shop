<%@ include file="navbar.jsp" %>

<div class="container mt-5" style="max-width: 400px;">
    <h3 class="text-center">Admin Login</h3>

    <form action="login" method="post">
        <div class="mb-3">
            <label>Username</label>
            <input type="text" name="username" class="form-control" required>
        </div>

        <div class="mb-3">
            <label>Password</label>
            <input type="password" name="password" class="form-control" required>
        </div>

        <button class="btn btn-dark w-100">Login</button>
    </form>
</div>
