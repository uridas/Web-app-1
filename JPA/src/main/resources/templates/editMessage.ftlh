<!DOCTYPE html>
<html>
	<head>
		<meta charset="UTF-8">
		<title>Edit Message</title>
		<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
		<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js" integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI" crossorigin="anonymous"></script>
		<link rel="stylesheet" href="/css/styles.css">
	</head>
	<body>
		<h5>Edit Name's Message</h5>
			<form action="/editmessage" method="post">
			<input type="hidden" name="id" value="${id}" />
			<textarea name="message" rows="10" cols="50">${message}</textarea>
			<#if messageFieldError??>
				<div class="center-text">
		        	<span class="error-message">
		        		${messageFieldError}
		    		</span>
		    	</div>
			</#if>
			<div class="center-button">
				<a class="btn btn-primary" href="/guestBook" role="button">Back</a>
				<input class="btn btn-primary" type="submit" value="Submit">
			</div>
		</form>
	</body>
</html>