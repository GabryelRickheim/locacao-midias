<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<c:set var="cp" value="${pageContext.request.contextPath}"/>

<!DOCTYPE html>
<html lang="en" style="height: 100%; width: 100%; margin: 0;">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.5">
    <link href="${cp}/css/bootstrap.min.css" rel="stylesheet">
    <title>Locação de Mídias</title>
</head>

<body data-bs-theme="dark" style="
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
                <div class="card col-sm-5" style="width: fit-content; margin: auto auto; margin-top: 5vh; padding: 15px ; outline: 1px rgb(59,113,202) solid; border-radius: 5px;"">
                    <h5>Excluir Cliente</h5>
                    <form action="${cp}/processaClientes" method="POST">
                        <input type="hidden" name="acao" value="excluir" />
                        <input type="hidden" name="id" value="${requestScope.cliente.id}" />
                        <table>
                            <tbody style="vertical-align: middle;">
                              <tr>
                                <th scope="row" style="text-align: end;">Nome: </th>
                                <td>
                                    ${requestScope.cliente.nome}
                                </td>
                              </tr>
                                <tr>
                                    <th scope="row" style="text-align: end;">Sobrenome: </th>
                                    <td>
                                        ${requestScope.cliente.sobrenome}
                                    </td>
                                </tr>
                                <tr>
                                    <th scope="row" style="text-align: end;">Data de Nascimento: </th>
                                    <td>
                                        <fmt:formatDate 
                                        pattern="dd/MM/yyyy"
                                        value="${requestScope.cliente.dataNascimento}"
                                        var="data" scope="page"/>
                                        ${data}
                                    </td>
                                </tr>
                                <tr>
                                    <th scope="row" style="text-align: end;">CPF: </th>
                                    <td>
                                        ${requestScope.cliente.cpf}
                                    </td>
                                </tr>
                                <tr>
                                    <th scope="row" style="text-align: end;">E-mail: </th>
                                    <td>
                                        ${requestScope.cliente.email}
                                    </td>
                                </tr>
                                <th scope="row" style="text-align: end;">Logradouro: </th>
                                    <td>
                                        ${requestScope.cliente.logradouro}
                                    </td>
                                </tr>
                                <tr>
                                    <th scope="row" style="text-align: end;">Número: </th>
                                    <td>
                                        ${requestScope.cliente.numero}
                                    </td>
                                </tr>
                                <tr>
                                    <th scope="row" style="text-align: end;">Bairro: </th>
                                    <td>
                                        ${requestScope.cliente.bairro}
                                    </td>
                                </tr>
                                <tr>
                                    <th scope="row" style="text-align: end;">CEP: </th>
                                    <td>
                                        ${requestScope.cliente.cep}
                                    </td>
                                </tr>
                                <tr>
                                    <th scope="row" style="text-align: end;">Cidade: </th>
                                    <td>
                                        ${requestScope.cliente.cidade.nome}
                                    </td>
                                </tr>
                            </tbody>
                        </table>
                        <br/>
                        <div class="d-grid gap-2 d-md-inline">
                            <a href="${cp}/clientes/listagem.jsp" class="btn btn-secondary">Cancelar</a>
                            <button type="submit" class="btn btn-danger" value="excluir">Excluir</button>
                        </div>
                      </form>
                    </div>
                </div>
            </div>
        </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js" integrity="sha384-geWF76RCwLtnZ8qwWowPQNguL3RmwHVBC9FhGdlKrxdiJJigb/j/68SIy3Te4Bkz" crossorigin="anonymous"></script>
</body>

</html>