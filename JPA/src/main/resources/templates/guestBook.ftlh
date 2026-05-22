<!DOCTYPE html>
<html>
	<head>
		<meta charset="UTF-8">
		<title>Guest Book</title>
		<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
		<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js" integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI" crossorigin="anonymous"></script>
		<link rel="stylesheet" href="/css/styles.css">
	</head>
	<body>
		<h4>Welcome ${name_of_user}</h4>
		<br />
		<div class="center-button">
			<a class="btn btn-primary" href="/addmessage" role="button">New Message</a>
			<a class="btn btn-primary" href="/logout" role="button">Logout</a>
		</div>
		<br />
		<#list sql_table>
			<table class="center-text center-table">
    			<tr>
    				<th>Name</th><th>Message</th><th>Date</th><th>Edit</th><th>Delete</th>
    			</tr>
		    	<#items as k>
		    		<#if k?index % 2 == 0>
		    			<tr class="hover-row">
		    				<td>${(k.user.name)!"Unknown"}</td><td>${k.message}</td><td>${k.date?date("iso")?string("dd MMMM yyyy")}</td>
	    					<td><a class="btn btn-primary" href="/editmessage/${k.id}" role="button">Edit</a></td>
	    					<td><a class="btn btn-primary" href="/deletemessage/${k.id}" role="button">Delete</a></td>
	    				</tr>
		    		<#else>
		    			<tr class="hover-row alternating-row">
		    				<td>${(k.user.name)!"Unknown"}</td><td>${k.message}</td><td>${k.date?date("iso")?string("dd MMMM yyyy")}</td>
	    					<td><a class="btn btn-primary" href="/editmessage/${k.id}" role="button">Edit</a></td>
	    					<td><a class="btn btn-primary" href="/deletemessage/${k.id}" role="button">Delete</a></td>
	    				</tr>
		    		</#if>
				</#items>
			</table>
		<#else>
			<h6>No Message</h6>
		</#list>
	</body>
</html>