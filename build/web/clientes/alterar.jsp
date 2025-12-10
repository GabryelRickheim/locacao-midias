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
                <div class="card col-sm-7" style="width: fit-content; margin: auto auto; margin-top: 5vh; padding: 15px ; outline: 1px rgb(59,113,202) solid; border-radius: 5px;"">
                    <h5 style="text-align: left;">Editar Cliente</h5>
                    <form action="${cp}/processaClientes" method="POST">
                        <input type="hidden" name="acao" value="alterar" />
                        <input type="hidden" name="id" value="${requestScope.cliente.id}" />
                        <table class="table table-striped">
                            <tbody style="vertical-align: middle;">
                              <tr>
                                <th scope="row">Nome</th>
                                <td>
                                    <input type="text" class="form-control" maxlength="30" size="30" id="nome" name="nome" 
                                    placeholder = "Nome do Cliente" value="${requestScope.cliente.nome}" required>
                                </td>
                              </tr>
                              <tr>
                                <th scope="row">Sobrenome</th>
                                <td>
                                    <input type="text" class="form-control" maxlength="30" size="30" id="sobrenome" name="sobrenome" 
                                    placeholder = "Sobrenome do Cliente" value="${requestScope.cliente.sobrenome}" required>
                                </td>
                              </tr>
                              <tr>
                                <th scope="row">Data de Nascimento</th>
                                <td>
                                    <fmt:formatDate 
                                        pattern="yyyy-MM-dd"
                                        value="${requestScope.cliente.dataNascimento}"
                                        var="data" scope="page"/>

                                    <input name="dataNascimento" class="form-control" type="date" size="8" placeholder="dd/mm/aaaa" required value="${data}"/>
                                </td>
                              </tr>
                                <tr>
                                    <th scope="row">CPF</th>
                                    <td>
                                        <input name="cpf"
                                            class="form-control"
                                            type="text"
                                            size="13"
                                            pattern="\d{3}.\d{3}.\d{3}-\d{2}"
                                            placeholder="999.999.999-99"
                                            required
                                            value="${requestScope.cliente.cpf}"/>
                                    </td>
                                </tr>
                                <tr>
                                    <th scope="row">Email</th>
                                    <td>
                                      <input name="email"
                                             type="email"
                                             class="form-control"
                                             size="20"
                                             maxlength="60"
                                             required
                                             value="${requestScope.cliente.email}"/>
                                    </td>
                                  </tr>
                                  <tr>
                                    <th scope="row">Logradouro</th>
                                    <td>
                                      <input name="logradouro"
                                             type="text"
                                             class="form-control"
                                             size="25"
                                             maxlength="50"
                                             required
                                             value="${requestScope.cliente.logradouro}"/>
                                    </td>
                                  </tr>
                                  <tr>
                                    <th scope="row">Número</th>
                                    <td>
                                      <input name="numero"
                                             type="text"
                                             class="form-control"
                                             size="6"
                                             maxlength="6"
                                             required
                                             value="${requestScope.cliente.numero}"/>
                                    </td>
                                  </tr>
                                  <tr>
                                    <th scope="row">Bairro</th>
                                    <td>
                                      <input name="bairro"
                                             type="text"
                                             class="form-control"
                                             size="15"
                                             maxlength="30" size="30"
                                             value="${requestScope.cliente.bairro}"/>
                                    </td>
                                  </tr>
                                  <tr>
                                    <th scope="row">CEP</th>
                                    <td>
                                      <input name="cep"
                                             type="text"
                                             class="form-control"
                                             size="7"
                                             pattern="\d{5}-\d{3}"
                                             placeholder="99999-999"
                                             required
                                             value="${requestScope.cliente.cep}"/>
                                    </td>
                                  </tr>

                            <tr>
                                <th scope="row">Cidade</th>
                                <td>
                                    <jsp:useBean id="servicosCI" scope="page" class="locacaomidias.servicos.CidadeServices"/>
                                    <select class="form-select" name="cidade" id="cidade" required>
                                        <option value="">Selecione uma Cidade</option>
                                        <c:forEach items="${servicosCI.todos}" var="cidade">
                                            <c:choose>
                                                <c:when test="${requestScope.cliente.cidade.id eq cidade.id}">
                                                    <option value="${cidade.id}" selected>
                                                        ${cidade.nome}
                                                    </option>
                                                </c:when>
                                                <c:otherwise>
                                                    <option value="${cidade.id}">
                                                        ${cidade.nome}
                                                    </option>
                                                </c:otherwise>
                                            </c:choose>
                                        </c:forEach>
                                    </select>
                                </td>
                            </tr>
                            </tbody>
                        </table>
                        <button type="submit" class="btn btn-primary" value="alterar">Enviar</button>
                      </form>
                    </div>
                </div>
            </div>
        </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js" integrity="sha384-geWF76RCwLtnZ8qwWowPQNguL3RmwHVBC9FhGdlKrxdiJJigb/j/68SIy3Te4Bkz" crossorigin="anonymous"></script>
</body>

</html>