const laneHorizontalEl = document.getElementById('lane-horizontal');
const laneVerticalEl = document.getElementById('lane-vertical');
const stopLineHorizontalEl = document.getElementById('stop-line-horizontal');
const stopLineVerticalEl = document.getElementById('stop-line-vertical');
const CELL_SIZE = 50;
let configApplied = false;

function startSimulation() {
    document.getElementById('welcome').style.display = 'none';
    document.getElementById('simulation').style.display = 'block';
}

// Fetch simulation status every second
setInterval(fetchStatus, 1000);

function fetchStatus() {
    fetch('/api/traffic/status')
        .then(res => res.json())
        .then(data => {
            updateTrafficLight(data.signals);
            updateVehicles(data.vehicles.horizontal, laneHorizontalEl, 'horizontal');
            updateVehicles(data.vehicles.vertical, laneVerticalEl, 'vertical');
            if (!configApplied && data.config) {
                applyConfig(data.config);
                configApplied = true;
            }
        });
}

function updateTrafficLight(signals) {
    const lights = document.querySelectorAll('.light');
    lights.forEach(light => {
        const direction = light.dataset.direction;
        const activeColor = signals[direction];
        if (light.dataset.color === activeColor) {
            light.classList.add('active');
        } else {
            light.classList.remove('active');
        }
    });
}

function updateVehicles(vehicleArray, laneEl, direction) {
    const activeIds = new Set();

    vehicleArray.forEach(vehicle => {
        const vehicleId = `${direction}-${vehicle.id}`;
        activeIds.add(vehicleId);

        let vehicleEl = document.getElementById(vehicleId);
        if (!vehicleEl) {
            vehicleEl = document.createElement('div');
            vehicleEl.id = vehicleId;
            vehicleEl.classList.add('vehicle', vehicle.type);
            if (direction === 'vertical') {
                vehicleEl.classList.add('vertical');
            }
            laneEl.appendChild(vehicleEl);
        }

        if (direction === 'horizontal') {
            vehicleEl.style.transform = `translateX(${vehicle.position * CELL_SIZE}px)`;
        } else {
            vehicleEl.style.transform = `translateY(${vehicle.position * CELL_SIZE}px)`;
        }
    });

    laneEl.querySelectorAll('.vehicle').forEach(vehicleEl => {
        if (!activeIds.has(vehicleEl.id)) {
            vehicleEl.remove();
        }
    });
}

function applyConfig(config) {
    if (config.stopPositions) {
        stopLineHorizontalEl.style.left = `${config.stopPositions.horizontal * CELL_SIZE}px`;
        stopLineVerticalEl.style.top = `${config.stopPositions.vertical * CELL_SIZE}px`;
    }
}

// Manual traffic light change
function changeSignal() {
    fetch('/api/traffic/signal/next', { method: 'POST' });
}

// Add a vehicle
function addVehicle(type, direction) {
    fetch(`/api/traffic/vehicle/add?type=${type}&direction=${direction}`, { method: 'POST' });
}
