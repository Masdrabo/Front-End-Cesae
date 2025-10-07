//Exercicio 1

//let myName = "Ricardo";

//let myLuckyNumber = 7;

//alert(myName + " " + myLuckyNumber);




// Exercico 2

// const message = " TASTE THE RAINBOW! ";

// let whisper = message.trim().toLowerCase();

// console.log(whisper);

// console.log(whisper.toLowerCase().trim().)





// Exercicio 3

// const word = "skateboard";

// let wordtemp = word.substring(0, 5);

// console.log(wordtemp);

// wordtemp = wordtemp.replace("e","o");

// let facialHair = wordtemp;

// console.log(facialHair);

// Resolução;

// const word = "Skateboard";

// let wordtemp = word.substring(0, 5);

// let wordrest = word.substring(5,10);

// let facialHair = wordrest.replace("o","e");

// console.log(facialHair);




// Exercicio 4:

// let nome = prompt("Qual o seu primeiro e último nome?");

// console.log(nome);
// // alert("Nome completo: " + nome);

// alert(`Nome Completo: ${nome}`);

// ATENÇAO!!! NEste caso coloca-se o acento agudo no caso de string dentro do alert!






// Ficha Prática 01:

// Exercicio 01:

// let frase = "Aprender JavaScript é divertido!"

// console.log(frase.length);






// Exercicio 02:

// JavaScript é demais!

// const frase = "JavaScript é demais!";

// let caracter01 = frase.substring(0,1);

// console.log(caracter01);

// let caracter02 = frase.substring(10,11);

// console.log(caracter02);

// Resolução:

// console.log(frase[0]);
// console.log(frase[10]);

// console.log(`Na posição 0 esta a letra ${frase[0]} \n e posição 10  ${frase[10]}`);






// Exercicio 03:

// let frase = "A Lais é a melhor formadora do mundo.";

// // Para colocar em Maiuscula:
// console.log(frase.toUpperCase());

// // Para colocar em Minuscula:
// console.log(frase.toLowerCase());






// // Exercicio 04:

// let frase = "Eu adoro programar em JAVA!"

// // Substituir a palavra JAVA por JavaScript

// console.log(frase.replace("JAVA", "JavaScript"));






// Exercicio 05:

// let frase = "A prática leva à perfeição";

// // para ver se inclui "prática" na frase e responder em Booleano
// console.log(frase.includes("prática"));

// console.log(frase.includes("disparate"));






// // Exercicio 06:

// let frase = ["banana","maçã","uva","abacaxi"];
// //frase.push("maracujá");

// console.log(frase);
// // procurando na INternet encontrei []

// // console.log(frase.substring(0,6));
// // console.log(frase.substring(8,12));
// // console.log(frase.substring(14,17));
// // console.log(frase.substring(19,26));

// Resolução:

// let frutasString = "banana, maça, uva, abacaxi";
// let listaFrutas = frutasString.split(",");
// console.log(listaFrutas);






// // Exercicio 07:

// let frase = "Front-end Developer";

// // Extrair a palavra Front-End

// console.log(frase.substring(0, 9));

// console.log(frase.substring(10, 19));







// // Exercicio 08:

// let nome = "Ricardo";

// let sobrenome = "Oliveira";

// let idade = "40";

// console.log(`Meu nome é ${nome} ${sobrenome} e tenho ${idade} anos.`);







// // Exercicio 09:

// let frase = "      Os espaços são chatos!       "

// console.log(frase.trim());







// // Exercicio 10:

// let nome = "Ricardo";

// let idade = 40;

// let profissao = "Front-end Developer"

// console.log(`Meu nome é ${nome}, tenho ${idade} anos e trabalho como ${profissao}`);






// // Exercicio 11:

// let preco = 50;

// let quantidade = 3;

// console.log(`O preço total da compra é ${preco*quantidade} Euros`);






// // Exercicio 12:

// let frase = "JavaScript é incrível!";

// // Falar sobre a rasteira í.

// let contador = frase.split('i').length -1;

// console.log(`A frase contem ${contador} "i"`);

// // let frase = "JavaScript é incrivel"
 
// // let contari = frase.split('i').length -1
// // console.log (`A frase contem ${contari} i`)
