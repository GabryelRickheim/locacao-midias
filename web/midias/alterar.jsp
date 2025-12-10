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
                    <h5 style="text-align: left;">Editar Midia</h5>
                    <form action="${cp}/processaMidias" method="POST">
                        <input type="hidden" name="acao" value="alterar" />
                        <input type="hidden" name="id" value="${requestScope.midia.id}" />
                        <table class="table table-striped">
                            <tbody style="vertical-align: middle;">
                              <tr>
                                <th scope="row">Título</th>
                                <td>
                                    <input type="text" class="form-control" maxlength="100" size="45" id="titulo" name="titulo" 
                                    placeholder = "Título" value="${requestScope.midia.titulo}" required>
                                </td>
                              </tr>
                            <tr>
                                <th scope="row">Ano</th>
                                <td>
                                    <input type="text" class="form-control" maxlength="100" size="4" id="anoLancamento" name="anoLancamento" 
                                    placeholder = "Ano" value="${requestScope.midia.anoLancamento}" required>
                                </td>
                            </tr>
                            <!--finish inputs-->
                            <tr>
                              <th scope="row">Código de Barras</th>
                              <td>
                                  <input type="text" class="form-control" maxlength="13" size="45" id="codigoBarras" name="codigoBarras" pattern="[0-9]{13}"
                                  placeholder = "Código de Barras" value="${requestScope.midia.codigoBarras}" required>
                              </td>
                            </tr>
                            <tr>
                                <th scope="row">Duração</th>
                                <td>
                                    <input type="number" class="form-control" maxlength="3" size="3" id="duracaoEmMinutos" name="duracaoEmMinutos" 
                                    placeholder = "Duração" value="${requestScope.midia.duracaoEmMinutos}" required>
                                </td>
                            </tr>
                            <tr>
                                <th scope="row">Ator Principal</th>
                                <td>
                                    <jsp:useBean id="servicosAP" scope="page" class="locacaomidias.servicos.AtorServices"/>
                                    <select class="form-select" name="atorPrincipal" id="atorPrincipal" required>
                                        <option value="">Selecione um Ator</option>
                                        <c:forEach items="${servicosAP.todos}" var="atorP">
                                            <c:choose>
                                                <c:when test="${requestScope.midia.atorPrincipal.id eq atorP.id}">
                                                    <option value="${atorP.id}" selected>${atorP.nome} ${atorP.sobrenome}</option>
                                                </c:when>
                                                <c:otherwise>
                                                    <option value="${atorP.id}">${atorP.nome} ${atorP.sobrenome}</option>
                                                </c:otherwise>
                                            </c:choose>
                                        </c:forEach>
                                    </select>
                                </td>
                            </tr>
                            <tr>
                                <th scope="row">Ator Coadjuvante</th>
                                <td>
                                    <jsp:useBean id="servicosAC" scope="page" class="locacaomidias.servicos.AtorServices"/>
                                    <select class="form-select" name="atorCoadjuvante" id="atorCoadjuvante" required>
                                        <option value="">Selecione um Ator</option>
                                        <c:forEach items="${servicosAC.todos}" var="atorC">
                                            <c:choose>
                                                <c:when test="${requestScope.midia.atorCoadjuvante.id eq atorC.id}">
                                                    <option value="${atorC.id}" selected>${atorC.nome} ${atorC.sobrenome}</option>
                                                </c:when>
                                                <c:otherwise>
                                                    <option value="${atorC.id}">${atorC.nome} ${atorC.sobrenome}</option>
                                                </c:otherwise>
                                            </c:choose>
                                        </c:forEach>
                                    </select>
                                </td>
                            </tr>
                            <tr>
                                <th scope="row">Gênero</th>
                                <td>
                                    <jsp:useBean id="servicosG" scope="page" class="locacaomidias.servicos.GeneroServices"/>
                                    <select class="form-select" name="genero" id="genero" required>
                                        <option value="">Selecione um Gênero</option>
                                        <c:forEach items="${servicosG.todos}" var="genero">
                                            <c:choose>
                                                <c:when test="${requestScope.midia.genero.id eq genero.id}">
                                                    <option value="${genero.id}" selected>${genero.descricao}</option>
                                                </c:when>
                                                <c:otherwise>
                                                    <option value="${genero.id}">${genero.descricao}</option>
                                                </c:otherwise>
                                            </c:choose>
                                        </c:forEach>
                                    </select>
                                </td>
                            </tr>
                            <tr>
                                <th scope="row">Classificação Etária</th>
                                <td>
                                    <jsp:useBean id="servicosCE" scope="page" class="locacaomidias.servicos.ClassificacaoEtariaServices"/>
                                    <select class="form-select" name="classificacaoEtaria" id="classificacaoEtaria" required>
                                        <option value="">Selecione uma Classificação Etária</option>
                                        <c:forEach items="${servicosCE.todos}" var="classificacaoEtaria">
                                            <c:choose>
                                                <c:when test="${requestScope.midia.classificacao_etaria.id eq classificacaoEtaria.id}">
                                                    <option value="${classificacaoEtaria.id}" selected>${classificacaoEtaria.descricao}</option>
                                                </c:when>
                                                <c:otherwise>
                                                    <option value="${classificacaoEtaria.id}">${classificacaoEtaria.descricao}</option>
                                                </c:otherwise>
                                            </c:choose>
                                        </c:forEach>
                                    </select>
                                </td>
                            </tr>
                            <tr>
                                <th scope="row">Classificação Interna</th>
                                <td>
                                    <jsp:useBean id="servicosCI" scope="page" class="locacaomidias.servicos.ClassificacaoInternaServices"/>
                                    <select class="form-select" name="classificacaoInterna" id="classificacaoInterna" required>
                                        <option value="">Selecione uma Classificação Interna</option>
                                        <c:forEach items="${servicosCI.todos}" var="classificacaoInterna">
                                            <c:choose>
                                                <c:when test="${requestScope.midia.classificacao_interna.id eq classificacaoInterna.id}">
                                                    <option value="${classificacaoInterna.id}" selected>${classificacaoInterna.descricao}</option>
                                                </c:when>
                                                <c:otherwise>
                                                    <option value="${classificacaoInterna.id}">${classificacaoInterna.descricao}</option>
                                                </c:otherwise>
                                            </c:choose>
                                        </c:forEach>
                                    </select>
                                </td>
                            </tr>
                            <tr>
                                <th scope="row">Tipo</th>
                                <td>
                                    <jsp:useBean id="servicosT" scope="page" class="locacaomidias.servicos.TipoServices"/>
                                    <select class="form-select" name="tipo" id="tipo" required>
                                        <option value="">Selecione um Tipo</option>
                                        <c:forEach items="${servicosT.todos}" var="tipo">
                                            <c:choose>
                                                <c:when test="${requestScope.midia.tipo.id eq tipo.id}">
                                                    <option value="${tipo.id}" selected>${tipo.descricao}</option>
                                                </c:when>
                                                <c:otherwise>
                                                    <option value="${tipo.id}">${tipo.descricao}</option>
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