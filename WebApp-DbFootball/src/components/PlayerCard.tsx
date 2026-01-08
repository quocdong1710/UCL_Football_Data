interface Player {
    id: number;
    name: string;
    position: string;
    shirtNumber: number;
    portraitUrl: string;
    age: number;
}


export default function PlayerCard({ player, clubLogoUrl }: { player: Player; clubLogoUrl: string }) {
    return (
        <div className="bg-black text-white rounded-xl p-3 flex flex-col items-center shadow-md w-48">
            {/* NAME */}
            <h3 className="text-sm font-bold text-center mb-2">{player.name}</h3>

            {/* Portrait */}
            <div className="w-28 h-28 overflow-hidden rounded-md">
                <img
                    src={player.portraitUrl}
                    alt={player.name}
                    className="w-full h-full object-cover"
                />
            </div>

            {/* Info row */}
            <div className="flex items-center justify-between w-full mt-3 text-xs">
                {/* Club logo */}
                <img
                    src={clubLogoUrl}
                    alt="club logo"
                    className="w-8 h-8 rounded-full border border-gray-400"
                />

                {/* Number + Position */}
                <div className="flex flex-col items-center">
                    <span className="text-lg font-bold">{player.shirtNumber}</span>
                    <span className="uppercase text-gray-300">{player.position}</span>
                </div>

                {/* Age */}
                <span className="text-gray-300">{player.age}</span>
            </div>
        </div>
    );
}
