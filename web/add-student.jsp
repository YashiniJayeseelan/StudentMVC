<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html>
<head>
    <title>StudentMVC - Add New Student</title>
</head>
<body>

    <h2>Add New Student</h2>

    <form action="students" method="post">

        <label for="matricNo">Matric No:</label><br>
        <input type="text" id="matricNo" name="matricNo" required>
        <br><br>

        <label for="name">Full Name:</label><br>
        <input type="text" id="name" name="name" required>
        <br><br>

        <label for="email">Email:</label><br>
        <input type="email" id="email" name="email" required>
        <br><br>

        <label for="program">Program:</label><br>
        <input type="text" id="program" name="program" required>
        <br><br>

        <button type="submit">Save Student</button>

        <a href="students">Cancel / Back</a>

    </form>

</body>
</html>