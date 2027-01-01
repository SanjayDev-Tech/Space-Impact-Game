const API = "http://localhost:8080";
const canvas = document.getElementById("game");
const ctx = canvas.getContext("2d");

const keyMap = {
    ArrowUp: "up",
    ArrowDown: "down",
    ArrowLeft: "left",
    ArrowRight: "right",
    " ": "fire"
};



const stars = Array.from({ length: 60 }, () => ({
    x: Math.random() * canvas.width,
    y: Math.random() * canvas.height,
    size: Math.random() * 2 + 0.5,
    speed: Math.random() * 1.5 + 0.5
}));

function sendInput(key, pressed) {
    fetch(`${API}/input`, {
        method: "POST",
        body: `${key}=${pressed}`
    }).catch(() => {});
}

window.addEventListener("keydown", (e) => {
    if (keyMap[e.key]) {
        e.preventDefault();
        if (!e.repeat) {
            sendInput(keyMap[e.key], true);
        }
    }
});


  

window.addEventListener("keyup", (e) => {
    if (keyMap[e.key]) {
        sendInput(keyMap[e.key], false);
    }
});

function drawStars() {
    ctx.fillStyle = "rgba(226, 232, 240, 0.7)";
    for (const s of stars) {
        s.y += s.speed;
        if (s.y > canvas.height) {
            s.y = 0;
            s.x = Math.random() * canvas.width;
        }
        ctx.fillRect(s.x, s.y, s.size, s.size);
    }
}

function drawBullets(bullets) {
    ctx.save();
    ctx.fillStyle = "#e0f2fe";
    ctx.shadowColor = "#38bdf8";
    ctx.shadowBlur = 10;
    for (const b of bullets) {
        ctx.fillRect(b.x, b.y, b.w, b.h);
    }
    ctx.restore();
}

function drawPlayer(p) {
    ctx.save();

    ctx.fillStyle = "#f97316";
    ctx.shadowColor = "#f97316";
    ctx.shadowBlur = 10;
    ctx.beginPath();
    ctx.moveTo(p.x + p.w * 0.3, p.y + p.h);
    ctx.lineTo(p.x + p.w / 2, p.y + p.h + 10 + Math.random() * 6);
    ctx.lineTo(p.x + p.w * 0.7, p.y + p.h);
    ctx.closePath();
    ctx.fill();


    // Spaceship body 
    ctx.fillStyle = "#38bdf8";
    ctx.shadowColor = "#38bdf8";
    ctx.shadowBlur = 15;
    ctx.beginPath();
    ctx.moveTo(p.x + p.w / 2, p.y);
    ctx.lineTo(p.x, p.y + p.h);
    ctx.lineTo(p.x + p.w / 2, p.y + p.h - 6);
    ctx.lineTo(p.x + p.w, p.y + p.h);
    ctx.closePath();
    ctx.fill();

    ctx.restore();
}


let player = null;

async function fetchState() {
    try {
        const res = await fetch(`${API}/state`);
        player = await res.json();
    } catch (err) {
        console.error("State fetch error:", err);
    }
    setTimeout(fetchState, 16);
}

function render() {
    ctx.fillStyle = "#0b1120";
    ctx.fillRect(0, 0, canvas.width, canvas.height);

    drawStars();

    if (player && player.bullets) {
        drawBullets(player.bullets);
    }

    if (player && player.x !== undefined) {
        drawPlayer(player);
    }

    requestAnimationFrame(render);
}

fetchState();
render();