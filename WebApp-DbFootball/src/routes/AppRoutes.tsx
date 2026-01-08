import { BrowserRouter as Router, Route, Routes } from "react-router-dom";
import Home from "../pages/Home";
import Teams from "../pages/Teams";
import Players from "../pages/Players";
import PlayerInfo from "../pages/PlayerInfo"
import Header from "../components/Header";

const AppRoutes = () => {
    return (
        <Router>
            <Header />
            <Routes>
                {" "}
                <Route path="/" element={<Home />} />
                <Route path="/teams" element={<Teams />} />
                <Route path="/players/:teamId" element={<Players />} />
            </Routes>
        </Router>
    )
}

export default AppRoutes;