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

    <script src="${cp}/js/libs/jquery/jquery.min.js"></script>
    <script src="${cp}/js/libs/decimal.js/decimal.min.js"></script>
    <script src="${cp}/js/locacoes/novo.js"></script>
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
                    <h5 style="text-align: left;">Nova Locação</h5>
                    <form action="${cp}/processaLocacoes" method="POST" id="formNovaLocacao">
                        <input type="hidden" name="acao" value="inserir" />
                        <input type="hidden" name="itensLocacao" id="hiddenItensLocacao" />
                        <table>
                            <tbody style="vertical-align: middle;">
                                <tr>
                                    <td>
                                        <table class="table table-striped">
                                            <tbody style="vertical-align: middle;">
                                                <tr>
                                                    <th scope="row">
                                                    </th>
                                                    <td>
                                                    </td>
                                                </tr>
                                                <tr>
                                                    <th scope="row">Cliente</th>
                                                    <td>
                                                        <jsp:useBean id="servicosCL" class="locacaomidias.servicos.ClienteServices" />
                                                        <select class="form-select" name="cliente" id="cliente" required>
                                                            <option value="">Selecione um Cliente</option>
                                                            <c:forEach items="${servicosCL.todos}" var="cliente">
                                                                <option value="${cliente.id}">${cliente.nome} ${cliente.sobrenome}</option>
                                                            </c:forEach>
                                                        </select>
                                                    </td>
                                                </tr>
                                                <tr>
                                                    <th scope="row">Exemplar</th>
                                                    <td>
                                                        <jsp:useBean id="servicosEX" class="locacaomidias.servicos.ExemplarServices" />
                                                        <select class="form-select" name="exemplar" id="selectExemplar">
                                                            <option value="">Selecione um Exemplar</option>
                                                            <c:forEach items="${servicosEX.todos}" var="exemplar">
                                                                <c:choose>
                                                                    <c:when test="${exemplar.disponivel}">
                                                                        <fmt:formatNumber
                                                                            pattern="#.##"
                                                                            minIntegerDigits="1"
                                                                            minFractionDigits="2"
                                                                            maxFractionDigits="2"
                                                                            var="valorAluguel"
                                                                            scope="page"
                                                                            value="${exemplar.midia.classificacao_interna.valorAluguel}"/>
                                                                        <option value="${exemplar.codigo_interno}" data-titulo="${exemplar.midia.titulo}" data-valoraluguel="${exemplar.midia.classificacao_interna.valorAluguel}">${exemplar.midia.titulo} - R$ ${valorAluguel}</option>
                                                                    </c:when>
                                                                </c:choose>
                                                            </c:forEach>
                                                        </select>
                                                    </td>
                                                </tr>
                                                <tr>
                                                    <th scope="row">Total: </th>
                                                    <td>
                                                        <span id="total">R$ 0,00</span>
                                                    </td>
                                                </tr>
                                            </tbody>
                                        </table>
                                    </td>
                                    <td>
                                        <table>
                                            <tr>
                                                <td>
                                                    <input class="btn btn-secondary" id="btnInserir" type="button" value="&#x2795;"/>
                                                </td>
                                            </tr>
                                            <tr>
                                                <td>
                                                    <input class="btn btn-secondary" id="btnRemover" type="button" value="&#x2796;"/>
                                                </td>
                                            </tr>
                                            <tr>
                                                <td>
                                                    <input class="btn btn-secondary" id="btnLimpar" type="button" value="&#x274C;"/>
                                                </td>
                                            </tr>
                                        </table>
                                    </td>
                                    <td>
                                          <select multiple class="form-select" name="selectItensLocacao" id="selectItensLocacao" style="min-width:250px">
    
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