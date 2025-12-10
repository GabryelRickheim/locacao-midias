// Document ready (quando o documento estiver pronto)
$( () => {
    
    let itensLocacao = [];
    
    let fmtMoeda = new Intl.NumberFormat( 
        "pt-BR", {
            style: "currency",
            currency: "BRL"
        }
    );
    
    $( "#btnInserir" ).on( "click", event => {
        
        let $selectExemplar = $( "#selectExemplar" );
        
        let idExemplar = $selectExemplar.find( ":selected" ).val();
        let valorAluguel = $selectExemplar.find( ":selected" ).data( "valoraluguel" ).toString();
        let titulo = $selectExemplar.find( ":selected" ).data( "titulo" );
        
        // se o valor da locacao tem vírgula, troca por ponto
        if ( valorAluguel.includes( "," ) ) {
            valorAluguel = valorAluguel.replace( ",", "." );
        }
        
        if ( idExemplar !== null && idExemplar !== undefined && idExemplar !== "" ) {
            
            itensLocacao.push({
                exemplar: idExemplar,
                valorAluguel: valorAluguel,
                titulo: titulo
            });

            //remove selected option from select
            $selectExemplar.find( ":selected" ).remove();

            atualizarGUI();


        } else {
            
            alert( "Selecione um exemplar para inserir!" );
            
        } 
        
    });
    
    // ao clicar no botão remover
    $( "#btnRemover" ).on( "click", event => {
        
        // retorna um array com os values de todos os itens
        // (option) selecionados
        let selecao = $( "#selectItensLocacao" ).val();
        
        // se não selecionou nenhum
        if ( selecao.length === 0 ) {
            alert( "Selecione um item da locacao para remover!" );
            
            //se há seleção
        } else if ( confirm( "Deseja remover o(s) item(ns) da locacao selecionado(s)?" ) ) {
            
            // itera pela seleção
            for ( let i = 0; i < selecao.length; i++ ) {
                
                // busca sequencial nos itens de locacao
                for ( let j = 0; j < itensLocacao.length; j++ ) {
                    
                    let item = itensLocacao[j];
                    
                    if ( selecao[i] === item.exemplar ) {

                        $opt = $( "<option></option>" ).
                                html( `${item.titulo} - ` + 
                                `${fmtMoeda.format( item.valorAluguel )}`).val( `${item.exemplar}` );
                        $opt.attr( "data-valoraluguel", item.valorAluguel );
                        $opt.attr( "data-titulo", item.titulo );

                        $( "#selectExemplar" ).append( $opt );
                        itensLocacao.splice( j, 1 );
                        break;
                        
                    }
                    
                }
                
            }
            
            atualizarGUI();
            
        }
        
    });
    
    // ao clicar no botão limpar
    $( "#btnLimpar" ).on( "click", event => {
        if ( confirm( "Deseja remover todos os itens da locação?" ) ) {
            
            for ( let j = 0; j < itensLocacao.length; j++ ) {
                    
                let item = itensLocacao[j];

                $opt = $( "<option></option>" ).
                        html( `${item.titulo} - ` + 
                        `${fmtMoeda.format( item.valorAluguel )}`).val( `${item.exemplar}` );
                $opt.attr( "data-valoraluguel", item.valorAluguel );
                $opt.attr( "data-titulo", item.titulo );

                $( "#selectExemplar" ).append( $opt );
                
            }
            itensLocacao = [];
            atualizarGUI();
        }
    });
    
    // submissão da locacao
    $( "#formNovaLocacao" ).on( "submit", event => {
        
        if ( $( "#selectItensLocacao > option" ).length === 0 ) {
            alert( "Uma locação precisa conter pelo menos um item!" );
            return false;
        }
        
        return true;
        
    });
    
    
    let atualizarGUI = () => {
        
        let $select = $( "#selectItensLocacao" );
        let total = new Decimal( 0 );
        
        $select.html( "" );

        var selectList = $('#selectExemplar option');

        selectList.sort(function(a,b){
            a = a.value;
            b = b.value;

            return a-b;
        });

        $('#selectExemplar').html(selectList);
        
        itensLocacao.forEach( item => {
            
            let valorItem = new Decimal( item.valorAluguel );
            
            $opt = $( "<option></option>" ).
                    html( `${item.titulo} - ` + 
                    `${fmtMoeda.format( item.valorAluguel )}`).val( `${item.exemplar}` );
            
            $select.append( $opt );
            total = total.plus( item.valorAluguel );
            
        });
        
        $( "#total" ).html( fmtMoeda.format( total ) );
        $( "#hiddenItensLocacao" ).val( JSON.stringify( itensLocacao ) );
        
    };
    
});
