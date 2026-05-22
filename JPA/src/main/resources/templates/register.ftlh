<!DOCTYPE html>
<html>
	<head>
		<meta charset="UTF-8">
		<title>Register</title>
		<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
		<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js" integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI" crossorigin="anonymous"></script>
		<link rel="stylesheet" href="/css/styles.css">
	</head>
	<body>
		<h1>Register</h1>
		<br />
		<form action="/register" method="post">
			<table class="center-table">
				<tr>
					<td>Email</td>
					<td><input type="text" name="email">
						<#if emailFieldError??>
		        			<span class="error-message">
		        				${emailFieldError}
		    				</span>
						</#if>
					</td>
				</tr>
				<tr>
					<td>Name</td>
					<td><input type="text" name="name"></td>
				</tr>
				<tr>
					<td>Password</td>
					<td><input type="password" name="password">
						<#if passwordFieldError??>
		        			<span class="error-message">
		        				${passwordFieldError}
		    				</span>
						</#if>
					</td>
				</tr>
			</table>
			<br />
			<div class="center-button">
				<a class="btn btn-primary" href="/" role="button">Login</a>
				<input class="btn btn-primary" type="submit" value="Register">
			</div>
		</form>
	</body>
</html>