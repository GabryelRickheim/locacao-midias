<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="cp" value="${pageContext.request.contextPath}"/>

<!DOCTYPE html>
<html lang="en" style="height: 100%; width: 100%; margin: 0;">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.5">
    <link href="${cp}/css/bootstrap.min.css" rel="stylesheet">
    <title>Locação de Mídias</title>
</head>

<body style="
background-image: url('https://wallpaperaccess.com/full/2003189.jpg');
background-position: center;
background-size: cover;
height: 100%;
">

    <nav class="navbar navbar-expand-sm navbar-dark bg-dark">
          <div class="container">
            <a class="navbar-brand" href="${cp}/index.jsp">Locadora de Mídias</a>
            <button class="navbar-toggler d-lg-none" type="button" data-bs-toggle="collapse" data-bs-target="#collapsibleNavId" aria-controls="collapsibleNavId"
                aria-expanded="false" aria-label="Toggle navigation">
                <span class="navbar-toggler-icon"></span>
            </button>
            <div class="collapse navbar-collapse" id="collapsibleNavId">
                <ul class="navbar-nav me-auto mt-2 mt-lg-0">
                    <li class="nav-item"><a class="nav-link" href="${cp}/locacoes/listagem.jsp">Locações</a></li>
                    <li class="nav-item"><a class="nav-link" href="${cp}/midias/listagem.jsp">Mídias</a></li>
                    <li class="nav-item"><a class="nav-link" href="${cp}/exemplares/listagem.jsp">Exemplares</a></li>
                    <li class="nav-item"><a class="nav-link" href="${cp}/atores/listagem.jsp">Atores</a></li>
                    <li class="nav-item"><a class="nav-link" href="${cp}/generos/listagem.jsp">Gêneros</a></li>
                    <li class="nav-item"><a class="nav-link" href="${cp}/tipos/listagem.jsp">Tipos</a></li>
                    <li class="nav-item"><a class="nav-link" href="${cp}/classificacoesEtarias/listagem.jsp">Classificações Etárias</a></li>
                    <li class="nav-item"><a class="nav-link" href="${cp}/classificacoesInternas/listagem.jsp">Classificações Internas</a></li>
                    <li class="nav-item"><a class="nav-link" href="${cp}/clientes/listagem.jsp">Clientes</a></li>
                    <li class="nav-item"><a class="nav-link" href="${cp}/cidades/listagem.jsp">Cidades</a></li>
                    <li class="nav-item"><a class="nav-link" href="${cp}/estados/listagem.jsp">Estados</a></li>
                </ul>
            </div>
      </div>
    </nav>
    

    <div>
        <div align="center" class="container">
            <div class="row d-flex justify-content-center align-items-center" style="margin-top: 1.5vh;">

                </br>

                <div class="card border-primary" style="margin: 1.5vh 1.5vw; width: 14vw; min-width: 200px; height: 255px; border-width: 3px;">
                    <div class="card-body sm">
                        <h5 class="card-title">Locações</h5>
                        <img class="invert" style="height: 100px;" src="https://cdn-icons-png.flaticon.com/512/3399/3399106.png"/>
                        <br>
                        <br>
                        <a type="button" class="btn btn-outline-primary" href="${cp}/locacoes/listagem.jsp">Acessar</a>
                    </div>
                </div>

                <div class="card border-primary" style="margin: 1.5vh 1.5vw; width: 14vw; min-width: 200px; height: 255px; border-width: 3px;">
                    <div class="card-body sm">
                        <h5 class="card-title">Mídias</h5>
                        <img style="height: 100px;" src="https://static.thenounproject.com/png/1020506-200.png"/>
                        <br>
                        <br>
                        <a type="button" class="btn btn-outline-primary" href="${cp}/midias/listagem.jsp">Acessar</a>
                    </div>
                </div>

                <div class="card border-primary" style="margin: 1.5vh 1.5vw; width: 14vw; min-width: 200px; height: 255px; border-width: 3px;">
                    <div class="card-body sm">
                        <h5 class="card-title">Exemplares</h5>
                        <img style="height: 100px;" src="https://cdn.icon-icons.com/icons2/2845/PNG/512/dvd_logo_icon_181316.png"/>
                        <br>
                        <br>
                        <a type="button" class="btn btn-outline-primary" href="${cp}/exemplares/listagem.jsp">Acessar</a>
                    </div>
                </div>

                <div class="card border-primary" style="margin: 1.5vh 1.5vw; width: 14vw; min-width: 200px; height: 255px; border-width: 3px;">
                    <div class="card-body">
                        <h5 class="card-title">Atores</h5>
                        <img style="height: 100px;" src="https://static.thenounproject.com/png/4851855-200.png"/>
                        <br>
                        <br>
                        <a type="button" class="btn btn-outline-primary" href="${cp}/atores/listagem.jsp">Acessar</a>
                    </div>
                </div>
            
                <div class="card border-primary" style="margin: 1.5vh 1.5vw; width: 14vw; min-width: 200px; height: 255px; border-width: 3px;">
                    <div class="card-body sm">
                        <h5 class="card-title">Generos</h5>
                        <img style="height: 100px;" src="https://cdn-icons-png.flaticon.com/512/2603/2603910.png"/>
                        <br>
                        <br>
                        <a type="button" class="btn btn-outline-primary" href="${cp}/generos/listagem.jsp">Acessar</a>
                    </div>
                </div>

                <div class="card border-primary" style="margin: 1.5vh 1.5vw; width: 14vw; min-width: 200px; height: 255px; border-width: 3px;">
                    <div class="card-body sm">
                        <h5 class="card-title">Tipos</h5>
                        <img style="height: 100px;" src="https://cdn-icons-png.flaticon.com/512/2603/2603910.png"/>
                        <br>
                        <br>
                        <a type="button" class="btn btn-outline-primary" href="${cp}/tipos/listagem.jsp">Acessar</a>
                    </div>
                </div>
            
                <div class="card border-primary" style="margin: 1.5vh 1.5vw; width: 14vw; min-width: 200px; height: 255px; border-width: 3px;">
                    <div class="card-body sm">
                        <h5 class="card-title">Classificações<br>Etárias</h5>
                        <img style="height: 100px;" src="https://cdn-icons-png.flaticon.com/512/2603/2603910.png"/>
                        <br>
                        <br>
                        <a type="button" class="btn btn-outline-primary" href="${cp}/classificacoesEtarias/listagem.jsp">Acessar</a>
                    </div>
                </div>

                <div class="card border-primary" style="margin: 1.5vh 1.5vw; width: 14vw; min-width: 200px; height: 255px; border-width: 3px;">
                    <div class="card-body sm">
                        <h5 class="card-title">Classificações<br>Internas</h5>
                        <img style="height: 100px;" src="https://cdn-icons-png.flaticon.com/512/2603/2603910.png"/>
                        <br>
                        <br>
                        <a type="button" class="btn btn-outline-primary" href="${cp}/classificacoesInternas/listagem.jsp">Acessar</a>
                    </div>
                </div>
                
                <div class="card border-primary" style="margin: 1.5vh 1.5vw; width: 14vw; min-width: 200px; height: 255px; border-width: 3px;">
                    <div class="card-body sm">
                        <h5 class="card-title">Clientes</h5>
                        <img style="height: 100px;" src="https://static.thenounproject.com/png/4851855-200.png"/>
                        <br>
                        <br>
                        <a type="button" class="btn btn-outline-primary" href="${cp}/clientes/listagem.jsp">Acessar</a>
                    </div>
                </div>

                <div class="card border-primary" style="margin: 1.5vh 1.5vw; width: 14vw; min-width: 200px; height: 255px; border-width: 3px;">
                    <div class="card-body sm">
                        <h5 class="card-title">Cidades</h5>
                        <img style="height: 100px;" src="https://cdn-icons-png.flaticon.com/512/4783/4783446.png"/>
                        <br>
                        <br>
                        <a type="button" class="btn btn-outline-primary" href="${cp}/cidades/listagem.jsp">Acessar</a>
                    </div>
                </div>

                <div class="card border-primary" style="margin: 1.5vh 1.5vw; width: 14vw; min-width: 200px; height: 255px; border-width: 3px;">
                    <div class="card-body sm">
                        <h5 class="card-title">Estados</h5>
                        <img style="height: 100px;" src="https://static.thenounproject.com/png/1662528-200.png"/>
                        <br>
                        <br>
                        <a type="button" class="btn btn-outline-primary" href="${cp}/estados/listagem.jsp">Acessar</a>
                    </div>
                </div>

            </div>
        </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js" integrity="sha384-geWF76RCwLtnZ8qwWowPQNguL3RmwHVBC9FhGdlKrxdiJJigb/j/68SIy3Te4Bkz" crossorigin="anonymous"></script>
</body>

</html>