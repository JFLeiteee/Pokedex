
function criaCardPokemon() {
    fetch("/data/pokedex.json")
    .then(response => response.json())
    .then(data => {
        data.forEach(pokemon => {
            const container = document.getElementById("container");
            const card = document.createElement("div");
            card.classList.add("card");

            let types = "";

            const inTeam = teamPokemonIds.includes(pokemon.id);

            pokemon.type.forEach(type => {
                types += `
                    <p class="card-type ${type}">${type}</p>
                `;
            });

            card.innerHTML = `
                <a href="/pokemon/${pokemon.id}">
                    <div class="card-image-section">
                        <img src="${pokemon.image.hires}" alt="${pokemon.name}" class="pokemon-img"/>
                        ${inTeam ? '<img src="/images/pokeball-icon.png" class="pokeball-icon" alt="Pokeball">' : ''}
                    </div>
                    <div class="card-below">
                        <div class="card-name-section">
                            <span class="card-id">#${pokemon.id}</span><h2 class="card-name"> ${pokemon.name.english}</h2>
                        </div>
                        <div class="card-type-section">
                            ${types}
                        </div>
                    </div>
                </a>
            `;

            container.appendChild(card);
        });
    });
}

criaCardPokemon();

function procurarPokemon() {

    const searchInput = document.getElementById("search-searchbar");

    const searchTerm =
        searchInput.value
        .toLowerCase()
        .trim();

    let encontrou = false;
    const cards =
        document.querySelectorAll(".card");

    cards.forEach(card => {

        const pokemonName =
            card.querySelector(".card-name")
            .textContent
            .toLowerCase();
        
         if(pokemonName.includes(searchTerm)){

            card.style.display = "block";

            encontrou = true;

        } else {
            card.style.display ="none";
        }

        card.style.display =
            encontrou
            ? "block"
            : "none";

    });

     const mensagem =
        document.getElementById("nenhum-pokemon");

    mensagem.style.display = encontrou
        ? "none"
        : "block";

}

const searchInput =
    document.getElementById(
        "search-searchbar"
    );

searchInput.addEventListener(
    "input",
    procurarPokemon
);