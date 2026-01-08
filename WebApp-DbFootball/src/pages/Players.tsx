import * as React from 'react';
import { useEffect, useState } from 'react';
import { useNavigate, useParams } from 'react-router-dom';
import axios from 'axios';
import PlayerCard from '../components/PlayerCard';
import { getCrestLogoClb } from '../services/LocalStoreService';

interface Player {
    id: number;
    name: string;
    position: string;
    shirtNumber: number;
    portraitUrl: string;
    age: number;

}

export default function Players() {
    const { teamId } = useParams<{ teamId: string }>();
    const [players, setPlayers] = useState<Player[]>([]);
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState<string | null>(null);
    const clubLogoUrl = getCrestLogoClb(Number(teamId));
    const navigate = useNavigate();

    useEffect(() => {
        const fetchTeams = async () => {
            try {
                const res = await axios.get<{ result: Player[] }>(
                    `http://localhost:8080/football-data/api/teams/${teamId}`);
                setPlayers(res.data.result);
                console.log(res.data);
            } catch (err) {
                setError("Can't fetch team with id");
            } finally {
                setLoading(false);
            }

        };
        fetchTeams();
    }, [teamId]);

    const grouped = players.reduce<Record<string, Player[]>>((acc, player) => {
        const pos = player.position || "Other";
        if (!acc[pos]) acc[pos] = [];
        acc[pos].push(player);
        return acc;
    }, {});


    if (loading) return <p>Loading...</p>;
    if (error) return <p style={{ color: "red" }}>{error}</p>;

    return (
        <div className="bg-gray-900 min-h-screen p-6">
            {Object.entries(grouped).map(([position, list]) => (
                <div key={position} className="mb-8">
                    <h2 className="text-lg font-bold mb-4">{position}</h2>
                    <div className="grid grid-cols-2 md:grid-cols-4 lg:grid-cols-6 gap-4">
                        {(list as Player[]).map((p: Player) => (
                            <PlayerCard key={p.id} player={p} clubLogoUrl={clubLogoUrl || ""} />
                        ))}
                    </div>
                </div>
            ))}
        </div>
    );

}