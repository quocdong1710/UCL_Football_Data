// teams page component for a React application
import * as React from 'react';
import { useEffect, useState } from 'react';
import { useNavigate } from 'react-router-dom';
import axios from 'axios';
import { saveCrestLogoClb } from '../services/LocalStoreService';

interface Team {
    id: number;
    name: string;
    shortName: string;
    tla: string;
    crest: string;
    leagueCrest: string;
}

export default function Teams() {
    const [teams, setTeams] = useState<Team[]>([]);
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState<string | null>(null);
    const navigate = useNavigate();

    useEffect(() => {
        const fetchTeams = async () => {
            try {
                const res = await axios.get<{ result: Team[] }>(
                    "http://localhost:8080/football-data/api/teams/getAllTeams"
                );
                setTeams(res.data.result);
                res.data.result.forEach(team => {
                    saveCrestLogoClb(team.id, team.crest);
                })
                console.log(res.data);
            } catch (err) {
                setError("Can't fetch teams");
            } finally {
                setLoading(false);
            }
        };
        fetchTeams();
    }, []);

    const hanldeClick = (id: number) => {
        console.log("team id :", id);
        navigate(`/players/${id}`);
    }



    if (loading) return <p>Loading...</p>;
    if (error) return <p style={{ color: "red" }}>{error}</p>;

    return (
        <div style={{ padding: "20px" }}>
            <h2> Teams</h2>
            <div
                style={{
                    display: "grid",
                    gridTemplateColumns: "repeat(auto-fill,minmax(500px,1fr))",
                    gap: "20px",
                }}>

                {teams.map((team) => (
                    <div
                        key={team.id}
                        onClick={() => hanldeClick(team.id)}
                        style={{
                            display: 'flex',
                            alignItems: 'center',
                            justifyContent: 'space-between',
                            border: "1px solid #ccc",
                            borderRadius: "10px",
                            padding: "10px",
                            textAlign: "center",
                            background: "#fff",
                            gap: '15px',
                            cursor: 'pointer'
                        }}
                    >
                        {/* Logo team */}
                        <div style={{ flexShrink: 0 }}>
                            <img
                                src={team.crest}
                                alt={team.name}
                                style={{ width: "80px", height: "80px", objectFit: "contain" }}
                            />
                        </div>

                        {/* name team */}
                        <div style={{ display: "flex", flexDirection: "column", alignItems: "flex-start" }}>
                            <h4 style={{ color: "black", margin: "5px 0" }}>{team.name}</h4>
                            <h4 style={{ color: "black", margin: "5px 0" }}>{team.shortName}</h4>
                            <h4 style={{ color: "black", margin: "5px 0" }}>{team.tla}</h4>
                        </div>

                        {/* Logo league */}
                        <div style={{ flexShrink: 0 }}>
                            <img
                                src={team.leagueCrest}
                                alt={team.name}
                                style={{ width: "80px", height: "80px", objectFit: "contain" }}>
                            </img>
                        </div>


                    </div>
                ))}
            </div>
        </div>
    );

}