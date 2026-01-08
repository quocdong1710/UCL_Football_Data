export const saveCrestLogoClb = (id: number, crest: string) => {
    localStorage.setItem(`clbLogo-${id}`, crest);
};

export const getCrestLogoClb = (id: number): string | null => {
    return localStorage.getItem(`clbLogo-${id}`);
};